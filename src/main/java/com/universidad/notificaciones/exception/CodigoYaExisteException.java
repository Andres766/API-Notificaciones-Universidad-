package com.universidad.notificaciones.exception;

public class CodigoYaExisteException extends RuntimeException {

    public CodigoYaExisteException(String codigo) {
        super("Ya existe una notificación con el código: " + codigo);
    }
}
