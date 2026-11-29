package com.utc.gimnasio.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SocioDTO {//Representa los datos que recibiremos para registrar un socio.
    @NotBlank (message = "El carnet es de caracter obligatorio")
    private String carnet;

    @NotBlank (message = "El nombre es de caracter obligatorio")//NotBlank impide que el campo este vacio
    @Size(min = 3, message = "El nombre como minimo debe de tener 03 caracteres")//Size establece una longitud mínima para el nombre
    private String nombre;
    
    @NotBlank(message = "La membresia es obligatoria")
    private String membresia;

    
    public String getCarnet(){//Get permite consultar el valor del atributo.
        return carnet;
    }

public void setCarnet(String carnet){//Set permite modificar el valor de un atributo. 
    this.carnet = carnet;
}

public String getNombre(){
    return nombre;
}
public void setNombre(String nombre){
    this.nombre = nombre; 
}

public String getMembresia(){
    return membresia;
}
public void setMembresia(String membresia){
    this.membresia = membresia;
}
}