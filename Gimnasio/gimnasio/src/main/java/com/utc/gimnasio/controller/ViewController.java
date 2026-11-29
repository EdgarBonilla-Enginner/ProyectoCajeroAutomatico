
package com.utc.gimnasio.controller;

import com.utc.gimnasio.dto.ClaseGrupalDTO;
import com.utc.gimnasio.service.ClaseGrupalService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class ViewController {

    private final ClaseGrupalService claseService;

    public ViewController(ClaseGrupalService claseService) {
        this.claseService = claseService;
    }

    // Mostrar todas las clases
    @GetMapping("/clases")
    public String mostrarClases(Model model) {

        model.addAttribute("clases", claseService.listarClases());

        return "clases";
    }

    // Mostrar formulario
    @GetMapping("/clases/nueva")
    public String mostrarFormulario(Model model) {

        model.addAttribute("clase", new ClaseGrupalDTO());

        return "formulario-clase";
    }

    // Guardar clase desde el formulario
    @PostMapping("/clases/guardar")
    public String guardarClase(
            @Valid @ModelAttribute("clase") ClaseGrupalDTO dto,
            BindingResult resultado,
            Model model) {

        if (resultado.hasErrors()) {
            return "formulario-clase";
        }

        claseService.crearClase(dto);

        return "redirect:/clases";
    }
}
