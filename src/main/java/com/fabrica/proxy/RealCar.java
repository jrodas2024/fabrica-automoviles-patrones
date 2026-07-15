package com.fabrica.proxy;

import com.fabrica.builder.Car;

public class RealCar implements CarAccess {
    private final Car car;

    public RealCar(Car car) {
        this.car = car;
    }

    @Override
    public void encender() {
        car.encender();
    }

    @Override
    public void apagar() {
        car.apagar();
    }

    @Override
    public String getNombreCliente() {
        return car.getNombreCliente();
    }

    @Override
    public Car getCar() {
        return car;
    }
}