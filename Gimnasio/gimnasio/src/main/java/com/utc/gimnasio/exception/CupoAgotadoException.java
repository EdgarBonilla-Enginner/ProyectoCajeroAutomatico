package com.utc.gimnasio.exception;

public class CupoAgotadoException extends RuntimeException {
    public CupoAgotadoException(String mensaje) {
        super(mensaje);
    }
}