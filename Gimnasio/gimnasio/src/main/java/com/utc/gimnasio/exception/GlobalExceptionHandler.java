
package com.utc.gimnasio.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ClaseNoEncontradaException.class)
    public ResponseEntity<Map<String, String>> claseNoEncontrada(
            ClaseNoEncontradaException ex) {
        return crearRespuesta(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(SocioNoEncontradoException.class)
    public ResponseEntity<Map<String, String>> socioNoEncontrado(
            SocioNoEncontradoException ex) {
        return crearRespuesta(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(ReservaNoEncontradaException.class)
    public ResponseEntity<Map<String, String>> reservaNoEncontrada(
            ReservaNoEncontradaException ex) {
        return crearRespuesta(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(ReservaDuplicadaException.class)
    public ResponseEntity<Map<String, String>> reservaDuplicada(
            ReservaDuplicadaException ex) {
        return crearRespuesta(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(SocioDuplicadoException.class)
    public ResponseEntity<Map<String, String>> socioDuplicado(
            SocioDuplicadoException ex) {
        return crearRespuesta(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(CupoAgotadoException.class)
    public ResponseEntity<Map<String, String>> cupoAgotado(
            CupoAgotadoException ex) {
        return crearRespuesta(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(ClaseConReservasException.class)
    public ResponseEntity<Map<String, String>> claseConReservas(
            ClaseConReservasException ex) {
        return crearRespuesta(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(TipoClaseInvalidoException.class)
    public ResponseEntity<Map<String, String>> tipoClaseInvalido(
            TipoClaseInvalidoException ex) {
        return crearRespuesta(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    @ExceptionHandler(CupoInvalidoException.class)
    public ResponseEntity<Map<String, String>> cupoInvalido(
            CupoInvalidoException ex) {
        return crearRespuesta(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    @ExceptionHandler(MembresiaInvalidaException.class)
    public ResponseEntity<Map<String, String>> membresiaInvalida(
            MembresiaInvalidaException ex) {
        return crearRespuesta(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    // Validaciones de campos realizadas por Spring Boot
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> erroresValidacion(
            MethodArgumentNotValidException ex) {

        String mensaje = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .findFirst()
                .orElse("Los datos enviados no son válidos");

        return crearRespuesta(HttpStatus.BAD_REQUEST, mensaje);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> argumentoInvalido(
            IllegalArgumentException ex) {
        return crearRespuesta(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, String>> estadoInvalido(
            IllegalStateException ex) {
        return crearRespuesta(HttpStatus.CONFLICT, ex.getMessage());
    }

    private ResponseEntity<Map<String, String>> crearRespuesta(
            HttpStatus estado, String mensaje) {

        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("error", mensaje);

        return ResponseEntity.status(estado).body(respuesta);
    }
}
