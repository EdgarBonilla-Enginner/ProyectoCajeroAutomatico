package com.utc.gimnasio.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.utc.gimnasio.model.Socio;
import com.utc.gimnasio.dto.SocioDTO;
import com.utc.gimnasio.service.SocioService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/socios")
public class SocioController {

    private final SocioService socioService;

    public SocioController(SocioService socioService) {
        this.socioService = socioService;
    }

    @GetMapping
    public List<Socio> listarSocios() {
        return socioService.listarSocios();
    }

    @GetMapping("/{carnet}")
public ResponseEntity<Socio> buscarSocio(
        @PathVariable String carnet) {

    Socio socio = socioService.buscarPorCarnet(carnet);

    return ResponseEntity.ok(socio);
}

    @PostMapping
    public ResponseEntity<Socio> registrarSocio(
            @Valid @RequestBody SocioDTO socioDTO) {

        Socio socio = socioService.registrarSocio(socioDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(socio);
    }
}