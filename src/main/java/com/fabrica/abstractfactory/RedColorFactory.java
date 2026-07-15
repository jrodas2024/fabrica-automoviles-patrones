package com.fabrica.abstractfactory;

import com.fabrica.builder.Car;

public class RedColorFactory extends ColorFactory {
    @Override
    public String getNombreColor() {
        return "Rojo";
    }

    @Override
    public void aplicarColor(Car car) {
        car.setColor("Rojo");
        System.out.println("Aplicando pintura Roja al auto");
    }
}
