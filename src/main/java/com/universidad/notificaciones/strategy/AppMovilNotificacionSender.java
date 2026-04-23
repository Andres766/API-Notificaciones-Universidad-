package com.universidad.notificaciones.strategy;

import com.universidad.notificaciones.domain.entity.Notificacion;
import com.universidad.notificaciones.domain.entity.NotificacionAppMovil;
import com.universidad.notificaciones.domain.enums.CanalNotificacion;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class AppMovilNotificacionSender implements NotificacionSender {

    @Override
    public void enviar(Notificacion notificacion) {
        NotificacionAppMovil app = (NotificacionAppMovil) notificacion;
        log.info("[APP_MOVIL] Enviando push a token: {} | Plataforma: {} | Título: {} | Mensaje: {}",
                app.getTokenDispositivo(),
                app.getPlataforma(),
                app.getTituloNotificacion(),
                app.getMensaje());
        // Aquí se integraría Firebase Cloud Messaging (FCM) o APNs
    }

    @Override
    public CanalNotificacion getCanal() {
        return CanalNotificacion.APP_MOVIL;
    }
}
