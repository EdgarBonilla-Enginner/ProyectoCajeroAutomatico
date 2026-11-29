
package com.utc.gimnasio.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.utc.gimnasio.dto.ClaseGrupalDTO;
import com.utc.gimnasio.model.ClaseGrupal;
import com.utc.gimnasio.service.ClaseGrupalService;

@RestController
@RequestMapping("/api/clases")
public class ClaseGrupalController {

    private final ClaseGrupalService claseService;

    public ClaseGrupalController(ClaseGrupalService claseService) {
        this.claseService = claseService;
    }

    // Listar todas las clases
    @GetMapping
    public List<ClaseGrupal> listarClases() {
        return claseService.listarClases();
    }

    // Listar clases disponibles
    @GetMapping("/disponibles")
    public List<ClaseGrupal> listarClasesDisponibles() {
        return claseService.listarClasesDisponibles();
    }

    // Obtener las clases más llenas
    @GetMapping("/top")
    public List<ClaseGrupal> listarTopClases() {
        return claseService.listarTopClases();
    }

    // Consultar ocupación promedio
    @GetMapping("/estadisticas/ocupacion")
    public ResponseEntity<Double> ocupacionPromedio() {
        return ResponseEntity.ok(claseService.ocupacionPromedio());
    }

    // Buscar una clase por ID
    @GetMapping("/{id}")
    public ClaseGrupal buscarClase(@PathVariable String id) {
        return claseService.buscarPorId(id);
    }

    // Crear una clase
    @PostMapping
    public ResponseEntity<ClaseGrupal> crearClase(
            @Valid @RequestBody ClaseGrupalDTO dto) {

        ClaseGrupal clase = claseService.crearClase(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(clase);
    }

    // Actualizar una clase
    @PutMapping("/{id}")
    public ResponseEntity<ClaseGrupal> actualizarClase(
            @PathVariable String id,
            @Valid @RequestBody ClaseGrupalDTO dto) {

        ClaseGrupal clase = claseService.actualizarClase(id, dto);

        return ResponseEntity.ok(clase);
    }

    // Eliminar una clase
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarClase(@PathVariable String id) {

        claseService.eliminarClase(id);

        return ResponseEntity.noContent().build();
    }
}
