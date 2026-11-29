package com.utc.gimnasio.model;

import java.util.HashSet;
import java.util.Set;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter
@Document (collection = "clases")
public class ClaseGrupal {

    @Id
    private String id;

    private String nombre;
    private String tipo;
    private String instructor;
    private String horario;

    private Integer cupoMaximo;
    private Integer duracionMinutos;

    //Este set evita que un mismo carnet se registre mas de una vez.
    private Set<String> sociosInscritos = new HashSet<>();
}
