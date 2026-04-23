package com.universidad.notificaciones.service;

import com.universidad.notificaciones.domain.enums.CanalNotificacion;
import com.universidad.notificaciones.domain.enums.EstadoNotificacion;
import com.universidad.notificaciones.domain.enums.TipoNotificacion;
import com.universidad.notificaciones.dto.request.NotificacionAppMovilRequest;
import com.universidad.notificaciones.dto.request.NotificacionEmailRequest;
import com.universidad.notificaciones.dto.request.NotificacionSmsRequest;
import com.universidad.notificaciones.dto.response.NotificacionResponse;

import java.util.List;

public interface NotificacionService {

    NotificacionResponse enviarEmail(NotificacionEmailRequest request);

    NotificacionResponse enviarSms(NotificacionSmsRequest request);

    NotificacionResponse enviarAppMovil(NotificacionAppMovilRequest request);

    NotificacionResponse buscarPorId(Long id);

    NotificacionResponse buscarPorCodigo(String codigo);

    List<NotificacionResponse> listarTodas();

    List<NotificacionResponse> listarPorEstado(EstadoNotificacion estado);

    List<NotificacionResponse> listarPorTipo(TipoNotificacion tipo);

    List<NotificacionResponse> listarPorCanal(CanalNotificacion canal);

    NotificacionResponse reenviar(Long id);

    void eliminar(Long id);
}
