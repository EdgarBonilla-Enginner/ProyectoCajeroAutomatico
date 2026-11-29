package com.utc.gimnasio.strategy;

import org.springframework.stereotype.Component;

@Component("ESTUDIANTE")
public class TarifaEstudiante implements TarifaStrategy {

    @Override
    public double calcularPrecio(double precioBase) {
        return precioBase * 0.70;
    }
}