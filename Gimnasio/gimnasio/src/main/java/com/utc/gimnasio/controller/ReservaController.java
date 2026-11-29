
package com.utc.gimnasio.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.utc.gimnasio.dto.ReservaResponse;
import com.utc.gimnasio.service.ReservaService;

@RestController
@RequestMapping("/api/clases/{id}/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    // Registrar una reserva
    @PostMapping("/{carnet}")
    public ResponseEntity<ReservaResponse> reservar(
            @PathVariable String id,
            @PathVariable String carnet) {

        ReservaResponse respuesta = reservaService.reservar(id, carnet);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(respuesta);
    }

    // Cancelar una reserva
    @DeleteMapping("/{carnet}")
    public ResponseEntity<Void> cancelarReserva(
            @PathVariable String id,
            @PathVariable String carnet) {

        reservaService.cancelarReserva(id, carnet);

        return ResponseEntity.noContent().build();
    }
}
