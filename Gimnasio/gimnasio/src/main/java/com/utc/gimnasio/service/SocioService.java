package com.utc.gimnasio.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.utc.gimnasio.dto.SocioDTO;
import com.utc.gimnasio.exception.MembresiaInvalidaException;
import com.utc.gimnasio.exception.SocioDuplicadoException;
import com.utc.gimnasio.exception.SocioNoEncontradoException;
import com.utc.gimnasio.model.Socio;
import com.utc.gimnasio.repository.SocioRepository;

@Service
public class SocioService {

    private final SocioRepository socioRepository;

    public SocioService(SocioRepository socioRepository) {
        this.socioRepository = socioRepository;
    }

    // Registrar socio
    public Socio registrarSocio(SocioDTO socioDTO) {

        if (socioRepository.findByCarnet(socioDTO.getCarnet()).isPresent()) {

            throw new SocioDuplicadoException(
                    "Ya existe un socio con este carnet");
        }

        String membresia = socioDTO.getMembresia();

        if (membresia == null || membresia.trim().isEmpty()) {

            throw new MembresiaInvalidaException(
                    "La membresía es obligatoria");
        }

        membresia = membresia.trim().toUpperCase();

        if (!membresia.equals("BASICA")
                && !membresia.equals("PREMIUM")
                && !membresia.equals("ESTUDIANTE")
                && !membresia.equals("CORPORATIVA")) {

            throw new MembresiaInvalidaException(
                    "Membresía no válida: " + membresia);
        }

        Socio socio = new Socio();

        socio.setCarnet(socioDTO.getCarnet());
        socio.setNombre(socioDTO.getNombre());
        socio.setMembresia(membresia);

        return socioRepository.save(socio);
    }

    // Listar socios
    public List<Socio> listarSocios() {

        return socioRepository.findAll();
    }

    // Buscar socio por carnet
    public Socio buscarPorCarnet(String carnet) {

        return socioRepository.findByCarnet(carnet)
                .orElseThrow(() -> new SocioNoEncontradoException(
                        "No existe un socio con ese carnet"));
    }
}
