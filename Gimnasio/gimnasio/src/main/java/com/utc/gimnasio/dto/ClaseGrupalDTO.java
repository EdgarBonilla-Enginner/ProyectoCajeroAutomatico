package com.utc.gimnasio.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ClaseGrupalDTO {

    @NotBlank(message =  "El nombre de la clase es de caracter Obligatorio")
    private String nombre; 

    @NotBlank (message = "El tipo de clase es obligatorio")
    private String tipo;

    @NotBlank (message = "El instructor es Obligatorio")
    private String instructor;

    @NotBlank (message = "El horario es Obligatorio")
    private String horario;

    @NotNull(message =  "El cupo maximo es obligatorio")//Impide que el cupo sea nulo
    @Min(value = 1, message = "El cupo minimo es 1 persona")//Debe de haber almenos 1 persona
    @Max(value = 30, message = "El cupo maximo es de 30 personas")//No puede sobre pasar de 30 personas
    private Integer cupoMaximo; 

public String getNombre(){
    return nombre;
}
public void setNombre(String nombre){
    this.nombre = nombre;
}
public String getTipo(){
    return tipo;
}
public void setTipo(String tipo){
    this.tipo = tipo; 
}
public String getInstructor(){
    return instructor;
}
public void setInstructor(String instructor){
    this.instructor = instructor;
}
public String getHorario(){
    return horario;
}
public void setHorario(String horario){
    this.horario = horario;
}
public  Integer getCupoMaximo(){
    return cupoMaximo;
}
public void setCupoMaximo(Integer cupoMaximo){
    this.cupoMaximo = cupoMaximo;
}
}
