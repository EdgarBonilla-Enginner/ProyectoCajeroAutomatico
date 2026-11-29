package com.utc.gimnasio.exception;

public class ClaseNoEncontradaException extends RuntimeException {
    public ClaseNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}