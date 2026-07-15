package com.fabrica.state;

import com.fabrica.builder.Car;

public class OffState implements State {
    @Override
    public void encender(Car car) {
        System.out.println("  Encendiendo el auto...");
        car.setEstado(new OnState());
    }

    @Override
    public void apagar(Car car) {
        System.out.println("  El auto ya esta apagado.");
    }

    @Override
    public String getNombre() {
        return "Apagado";
    }

    @Override
    public State clonar() {
        return new OffState();
    }
}
