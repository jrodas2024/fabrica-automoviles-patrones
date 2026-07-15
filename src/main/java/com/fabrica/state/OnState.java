package com.fabrica.state;

import com.fabrica.builder.Car;

public class OnState implements State {
    @Override
    public void encender(Car car) {
        System.out.println("  El auto ya esta encendido.");
    }

    @Override
    public void apagar(Car car) {
        System.out.println("  Apagando el auto...");
        car.setEstado(new OffState());
    }

    @Override
    public String getNombre() {
        return "Encendido";
    }

    @Override
    public State clonar() {
        return new OnState();
    }
}
