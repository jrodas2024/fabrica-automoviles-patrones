package com.fabrica.abstractfactory;

import com.fabrica.builder.Car;

public class BlackColorFactory extends ColorFactory {
    @Override
    public String getNombreColor() {
        return "Negro";
    }

    @Override
    public void aplicarColor(Car car) {
        car.setColor("Negro");
        System.out.println("Aplicando pintura Negra al auto");
    }
}
