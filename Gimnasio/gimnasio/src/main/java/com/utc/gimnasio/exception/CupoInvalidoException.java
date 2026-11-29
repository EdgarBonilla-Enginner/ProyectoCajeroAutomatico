package com.utc.gimnasio.exception;

public class CupoInvalidoException extends RuntimeException {
    public CupoInvalidoException(String mensaje) {
        super(mensaje);
    }
}