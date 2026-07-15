package com.fabrica.abstractfactory;

import com.fabrica.builder.Car;

public class BlueColorFactory extends ColorFactory {
    @Override
    public String getNombreColor() {
        return "Azul";
    }

    @Override
    public void aplicarColor(Car car) {
        car.setColor("Azul");
        System.out.println("Aplicando pintura Azul al auto");
    }
}
