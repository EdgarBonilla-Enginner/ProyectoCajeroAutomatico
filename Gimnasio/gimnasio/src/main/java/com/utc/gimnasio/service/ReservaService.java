package com.utc.gimnasio.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.utc.gimnasio.dto.ReservaResponse;
import com.utc.gimnasio.exception.CupoAgotadoException;
import com.utc.gimnasio.exception.MembresiaInvalidaException;
import com.utc.gimnasio.exception.ReservaDuplicadaException;
import com.utc.gimnasio.exception.ReservaNoEncontradaException;
import com.utc.gimnasio.exception.ClaseNoEncontradaException;
import com.utc.gimnasio.exception.SocioNoEncontradoException;
import com.utc.gimnasio.model.ClaseGrupal;
import com.utc.gimnasio.model.Socio;
import com.utc.gimnasio.observer.ClaseLlenaListener;
import com.utc.gimnasio.repository.ClaseGrupalRepository;
import com.utc.gimnasio.repository.SocioRepository;
import com.utc.gimnasio.strategy.TarifaStrategy;

@Service
public class ReservaService {

    private static final double PRECIO_BASE = 3500.0;

    private final SocioRepository socioRepository;
    private final ClaseGrupalRepository claseRepository;
    private final Map<String, TarifaStrategy> estrategias;
    private final List<ClaseLlenaListener> listeners;

    public ReservaService(
            SocioRepository socioRepository,
            ClaseGrupalRepository claseRepository,
            Map<String, TarifaStrategy> estrategias,
            List<ClaseLlenaListener> listeners) {

        this.socioRepository = socioRepository;
        this.claseRepository = claseRepository;
        this.estrategias = estrategias;
        this.listeners = listeners;
    }

    // ==========================================
    // REALIZAR RESERVA
    // ==========================================

    public ReservaResponse reservar(String claseId, String carnet) {

        Socio socio = socioRepository.findByCarnet(carnet)
                .orElseThrow(() -> new SocioNoEncontradoException(
                        "El socio no ha sido encontrado: " + carnet));

        ClaseGrupal clase = claseRepository.findById(claseId)
                .orElseThrow(() -> new ClaseNoEncontradaException(
                        "La clase no ha sido encontrada: " + claseId));

        // RN2 - No permitir reservas duplicadas
        if (clase.getSociosInscritos().contains(carnet)) {

            throw new ReservaDuplicadaException(
                    "El socio ya está inscrito en esta clase");
        }

        // RN1 - No superar el cupo máximo
        if (clase.getSociosInscritos().size()
                >= clase.getCupoMaximo()) {

            throw new CupoAgotadoException(
                    "La clase ya alcanzó su cupo máximo");
        }

        // Obtener membresía
        String membresia = socio.getMembresia();

        if (membresia == null || membresia.trim().isEmpty()) {

            throw new MembresiaInvalidaException(
                    "El socio no tiene una membresía válida");
        }

        membresia = membresia.trim().toUpperCase();

        // Strategy mediante Map
        TarifaStrategy estrategia = estrategias.get(membresia);

        if (estrategia == null) {

            throw new MembresiaInvalidaException(
                    "No existe una tarifa para la membresía: "
                            + membresia);
        }

        // Calcular precio según la estrategia
        double precioFinal =
                estrategia.calcularPrecio(PRECIO_BASE);

        // Registrar socio
        clase.getSociosInscritos().add(carnet);

        claseRepository.save(clase);

        // Observer
        // Solo notificar cuando la clase acaba de llenarse
        if (clase.getSociosInscritos().size()
                == clase.getCupoMaximo()) {

            for (ClaseLlenaListener listener : listeners) {
                listener.notificarClaseLlena(clase);
            }
        }

        // Builder
       return new ReservaResponse.Builder()
        .mensaje("Reserva realizada correctamente")
        .nombreClase(clase.getNombre())
        .horario(clase.getHorario())
        .carnetSocio(socio.getCarnet())
        .membresia(membresia)
        .precioFinal(precioFinal)
        .cuposRestantes(clase.getCupoMaximo() - clase.getSociosInscritos().size())
        .build();
    }

    // ==========================================
    // CANCELAR RESERVA
    // ==========================================

    public void cancelarReserva(
            String claseId,
            String carnet) {

        ClaseGrupal clase = claseRepository.findById(claseId)
                .orElseThrow(() -> new ClaseNoEncontradaException(
                        "La clase no ha sido encontrada: " + claseId));

        if (!clase.getSociosInscritos().contains(carnet)) {

            throw new ReservaNoEncontradaException(
                    "El socio no tiene una reserva en esta clase");
        }

        clase.getSociosInscritos().remove(carnet);

        claseRepository.save(clase);
    }
}