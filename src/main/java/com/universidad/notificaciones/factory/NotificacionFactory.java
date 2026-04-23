package com.universidad.notificaciones.factory;

import com.universidad.notificaciones.domain.entity.Notificacion;
import com.universidad.notificaciones.domain.entity.NotificacionAppMovil;
import com.universidad.notificaciones.domain.entity.NotificacionEmail;
import com.universidad.notificaciones.domain.entity.NotificacionSms;
import com.universidad.notificaciones.domain.enums.EstadoNotificacion;
import com.universidad.notificaciones.dto.request.NotificacionAppMovilRequest;
import com.universidad.notificaciones.dto.request.NotificacionEmailRequest;
import com.universidad.notificaciones.dto.request.NotificacionSmsRequest;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Factory: centraliza la creación de notificaciones.
 * Asigna los campos comunes y los específicos del canal en un único punto,
 * sin que el servicio conozca los detalles de construcción de cada subtipo.
 */
@Component
public class NotificacionFactory {

    public Notificacion crearEmail(NotificacionEmailRequest request) {
        NotificacionEmail notificacion = new NotificacionEmail();
        poblarCamposComunes(notificacion, request.getCodigo(), request.getDestinatario(),
                request.getMensaje(), request.getTipoNotificacion());
        notificacion.setEmailDestinatario(request.getEmailDestinatario());
        notificacion.setAsunto(request.getAsunto());
        notificacion.setCcDestinatarios(request.getCcDestinatarios());
        return notificacion;
    }

    public Notificacion crearSms(NotificacionSmsRequest request) {
        NotificacionSms notificacion = new NotificacionSms();
        poblarCamposComunes(notificacion, request.getCodigo(), request.getDestinatario(),
                request.getMensaje(), request.getTipoNotificacion());
        notificacion.setNumeroTelefono(request.getNumeroTelefono());
        notificacion.setCodigoPais(request.getCodigoPais());
        return notificacion;
    }

    public Notificacion crearAppMovil(NotificacionAppMovilRequest request) {
        NotificacionAppMovil notificacion = new NotificacionAppMovil();
        poblarCamposComunes(notificacion, request.getCodigo(), request.getDestinatario(),
                request.getMensaje(), request.getTipoNotificacion());
        notificacion.setTokenDispositivo(request.getTokenDispositivo());
        notificacion.setPlataforma(request.getPlataforma());
        notificacion.setTituloNotificacion(request.getTituloNotificacion());
        return notificacion;
    }

    private void poblarCamposComunes(Notificacion notificacion, String codigo, String destinatario,
                                     String mensaje, com.universidad.notificaciones.domain.enums.TipoNotificacion tipo) {
        notificacion.setCodigo(codigo);
        notificacion.setDestinatario(destinatario);
        notificacion.setMensaje(mensaje);
        notificacion.setTipoNotificacion(tipo);
        notificacion.setFechaEnvio(LocalDateTime.now());
        notificacion.setEstado(EstadoNotificacion.PENDIENTE);
    }
}
