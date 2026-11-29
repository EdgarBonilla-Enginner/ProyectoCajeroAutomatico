package com.utc.gimnasio.model;

// Importamos 
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Setter;//Genera automaticamente los metodos set.
import lombok.Getter;//Genera automaticamente los metodos get.
//Llamamos los getter y los setter
@Getter 
@Setter
@Document(collection =  "socios")

public class Socio {

    @Id
    private String id;

    private String carnet;
    private String nombre;
    private String membresia;
}
