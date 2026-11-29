package com.utc.gimnasio.strategy;

import org.springframework.stereotype.Component;

@Component("PREMIUM")
public class TarifaPremium implements TarifaStrategy {

    @Override
    public double calcularPrecio(double precioBase) {
        return precioBase * 0.50;
    }
}