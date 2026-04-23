package com.universidad.notificaciones.strategy;

import com.universidad.notificaciones.domain.entity.Notificacion;
import com.universidad.notificaciones.domain.entity.NotificacionSms;
import com.universidad.notificaciones.domain.enums.CanalNotificacion;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class SmsNotificacionSender implements NotificacionSender {

    @Override
    public void enviar(Notificacion notificacion) {
        NotificacionSms sms = (NotificacionSms) notificacion;
        log.info("[SMS] Enviando a: {}{} | Mensaje: {}",
                sms.getCodigoPais(),
                sms.getNumeroTelefono(),
                sms.getMensaje());
        // Aquí se integraría Twilio u otro proveedor SMS
    }

    @Override
    public CanalNotificacion getCanal() {
        return CanalNotificacion.SMS;
    }
}
