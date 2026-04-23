package com.universidad.notificaciones.strategy;

import com.universidad.notificaciones.domain.entity.Notificacion;
import com.universidad.notificaciones.domain.entity.NotificacionEmail;
import com.universidad.notificaciones.domain.enums.CanalNotificacion;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EmailNotificacionSender implements NotificacionSender {

    @Override
    public void enviar(Notificacion notificacion) {
        NotificacionEmail email = (NotificacionEmail) notificacion;
        log.info("[EMAIL] Enviando a: {} | Asunto: {} | CC: {} | Mensaje: {}",
                email.getEmailDestinatario(),
                email.getAsunto(),
                email.getCcDestinatarios() != null ? email.getCcDestinatarios() : "N/A",
                email.getMensaje());
        // Aquí se integraría JavaMailSender u otro proveedor SMTP
    }

    @Override
    public CanalNotificacion getCanal() {
        return CanalNotificacion.EMAIL;
    }
}
