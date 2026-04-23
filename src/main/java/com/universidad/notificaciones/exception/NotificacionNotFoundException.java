package com.universidad.notificaciones.exception;

public class NotificacionNotFoundException extends RuntimeException {

    public NotificacionNotFoundException(Long id) {
        super("No se encontró la notificación con id: " + id);
    }

    public NotificacionNotFoundException(String codigo) {
        super("No se encontró la notificación con código: " + codigo);
    }
}
