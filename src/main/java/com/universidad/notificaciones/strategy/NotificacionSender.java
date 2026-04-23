package com.universidad.notificaciones.strategy;

import com.universidad.notificaciones.domain.entity.Notificacion;
import com.universidad.notificaciones.domain.enums.CanalNotificacion;

/**
 * Strategy: define el contrato para enviar una notificación por cualquier canal.
 * Cada implementación encapsula la lógica específica del medio de envío.
 * Para agregar un nuevo canal basta con crear una nueva implementación sin tocar el resto del sistema.
 */
public interface NotificacionSender {

    void enviar(Notificacion notificacion);

    CanalNotificacion getCanal();
}
