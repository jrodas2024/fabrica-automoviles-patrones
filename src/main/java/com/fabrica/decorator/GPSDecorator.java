package com.fabrica.decorator;

import com.fabrica.builder.Car;

/**
 * Agrega un sistema de navegación GPS al automóvil.
 */
public class GPSDecorator extends CarDecorator {

    public GPSDecorator(Car carDecorado) {
        super(carDecorado);
    }

    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion()
                + "\n    + Sistema de Navegacion GPS";
    }

    @Override
    protected Car aplicarDecoracion(Car car) {
        return new GPSDecorator(car);
    }
}