package com.utc.gimnasio.strategy;

import org.springframework.stereotype.Component;

@Component("BASICA")
public class TarifaBasica implements TarifaStrategy {

    @Override
    public double calcularPrecio(double precioBase) {
        return precioBase;
    }
}