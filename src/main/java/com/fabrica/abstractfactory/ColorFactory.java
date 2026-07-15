package com.fabrica.abstractfactory;

import com.fabrica.builder.Car;

public abstract class ColorFactory {
    public abstract String getNombreColor();
    public abstract void aplicarColor(Car car);

    public Car crearAutoColor(Car car) {
        aplicarColor(car);
        return car;
    }
}
