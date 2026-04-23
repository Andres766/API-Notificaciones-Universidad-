package com.universidad.notificaciones.service.impl;

import com.universidad.notificaciones.domain.entity.Notificacion;
import com.universidad.notificaciones.domain.entity.NotificacionAppMovil;
import com.universidad.notificaciones.domain.entity.NotificacionEmail;
import com.universidad.notificaciones.domain.entity.NotificacionSms;
import com.universidad.notificaciones.domain.enums.CanalNotificacion;
import com.universidad.notificaciones.domain.enums.EstadoNotificacion;
import com.universidad.notificaciones.domain.enums.TipoNotificacion;
import com.universidad.notificaciones.dto.request.NotificacionAppMovilRequest;
import com.universidad.notificaciones.dto.request.NotificacionEmailRequest;
import com.universidad.notificaciones.dto.request.NotificacionSmsRequest;
import com.universidad.notificaciones.dto.response.NotificacionResponse;
import com.universidad.notificaciones.exception.CodigoYaExisteException;
import com.universidad.notificaciones.exception.NotificacionNotFoundException;
import com.universidad.notificaciones.factory.NotificacionFactory;
import com.universidad.notificaciones.repository.NotificacionRepository;
import com.universidad.notificaciones.service.NotificacionService;
import com.universidad.notificaciones.strategy.NotificacionSender;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
public class NotificacionServiceImpl implements NotificacionService {

    private final NotificacionRepository repository;
    private final NotificacionFactory factory;
    // Map de canal -> strategy, construido automáticamente con todos los senders registrados en Spring
    private final Map<CanalNotificacion, NotificacionSender> senders;

    public NotificacionServiceImpl(NotificacionRepository repository,
                                   NotificacionFactory factory,
                                   List<NotificacionSender> senderList) {
        this.repository = repository;
        this.factory = factory;
        this.senders = senderList.stream()
                .collect(Collectors.toMap(NotificacionSender::getCanal, Function.identity()));
    }

    @Override
    public NotificacionResponse enviarEmail(NotificacionEmailRequest request) {
        validarCodigoUnico(request.getCodigo());
        Notificacion notificacion = factory.crearEmail(request);
        return procesarEnvio(notificacion);
    }

    @Override
    public NotificacionResponse enviarSms(NotificacionSmsRequest request) {
        validarCodigoUnico(request.getCodigo());
        Notificacion notificacion = factory.crearSms(request);
        return procesarEnvio(notificacion);
    }

    @Override
    public NotificacionResponse enviarAppMovil(NotificacionAppMovilRequest request) {
        validarCodigoUnico(request.getCodigo());
        Notificacion notificacion = factory.crearAppMovil(request);
        return procesarEnvio(notificacion);
    }

    @Override
    @Transactional(readOnly = true)
    public NotificacionResponse buscarPorId(Long id) {
        return mapearRespuesta(obtenerPorId(id));
    }

    @Override
    @Transactional(readOnly = true)
    public NotificacionResponse buscarPorCodigo(String codigo) {
        Notificacion notificacion = repository.findByCodigo(codigo)
                .orElseThrow(() -> new NotificacionNotFoundException(codigo));
        return mapearRespuesta(notificacion);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificacionResponse> listarTodas() {
        return repository.findAll().stream().map(this::mapearRespuesta).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificacionResponse> listarPorEstado(EstadoNotificacion estado) {
        return repository.findByEstado(estado).stream().map(this::mapearRespuesta).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificacionResponse> listarPorTipo(TipoNotificacion tipo) {
        return repository.findByTipoNotificacion(tipo).stream().map(this::mapearRespuesta).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificacionResponse> listarPorCanal(CanalNotificacion canal) {
        return repository.findByCanalDiscriminator(canal.name()).stream().map(this::mapearRespuesta).toList();
    }

    @Override
    public NotificacionResponse reenviar(Long id) {
        Notificacion notificacion = obtenerPorId(id);
        notificacion.setEstado(EstadoNotificacion.PENDIENTE);
        return procesarEnvio(notificacion);
    }

    @Override
    public void eliminar(Long id) {
        Notificacion notificacion = obtenerPorId(id);
        repository.delete(notificacion);
    }

    // --- Métodos privados ---

    private NotificacionResponse procesarEnvio(Notificacion notificacion) {
        Notificacion guardada = repository.save(notificacion);
        try {
            NotificacionSender sender = senders.get(guardada.getCanal());
            sender.enviar(guardada);
            guardada.setEstado(EstadoNotificacion.ENVIADA);
        } catch (Exception e) {
            log.error("Error al enviar notificación {}: {}", guardada.getCodigo(), e.getMessage());
            guardada.setEstado(EstadoNotificacion.FALLIDA);
        }
        repository.save(guardada);
        return mapearRespuesta(guardada);
    }

    private void validarCodigoUnico(String codigo) {
        if (repository.existsByCodigo(codigo)) {
            throw new CodigoYaExisteException(codigo);
        }
    }

    private Notificacion obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotificacionNotFoundException(id));
    }

    private NotificacionResponse mapearRespuesta(Notificacion n) {
        NotificacionResponse.NotificacionResponseBuilder builder = NotificacionResponse.builder()
                .id(n.getId())
                .codigo(n.getCodigo())
                .destinatario(n.getDestinatario())
                .mensaje(n.getMensaje())
                .fechaEnvio(n.getFechaEnvio())
                .estado(n.getEstado())
                .tipoNotificacion(n.getTipoNotificacion())
                .canal(n.getCanal());

        if (n instanceof NotificacionEmail email) {
            builder.emailDestinatario(email.getEmailDestinatario())
                    .asunto(email.getAsunto())
                    .ccDestinatarios(email.getCcDestinatarios());
        } else if (n instanceof NotificacionSms sms) {
            builder.numeroTelefono(sms.getNumeroTelefono())
                    .codigoPais(sms.getCodigoPais());
        } else if (n instanceof NotificacionAppMovil app) {
            builder.tokenDispositivo(app.getTokenDispositivo())
                    .plataforma(app.getPlataforma())
                    .tituloNotificacion(app.getTituloNotificacion());
        }

        return builder.build();
    }
}
