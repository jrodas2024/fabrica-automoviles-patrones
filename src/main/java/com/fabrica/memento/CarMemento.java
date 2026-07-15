package com.fabrica.memento;

import com.fabrica.builder.Car;

public class CarMemento {
    private final Car instantanea;

    public CarMemento(Car car) {
        this.instantanea = car.clonar();
    }

    public Car getInstantanea() {
        return instantanea;
    }
}
