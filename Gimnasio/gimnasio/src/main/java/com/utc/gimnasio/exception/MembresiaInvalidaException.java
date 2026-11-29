package com.utc.gimnasio.exception;

public class MembresiaInvalidaException extends RuntimeException {
    public MembresiaInvalidaException(String mensaje) {
        super(mensaje);
    }
}