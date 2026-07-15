package com.fabrica.decorator;

import com.fabrica.builder.Car;

/**
 * Agrega un techo solar al automóvil.
 */
public class SunroofDecorator extends CarDecorator {

    public SunroofDecorator(Car carDecorado) {
        super(carDecorado);
    }

    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion()
                + "\n    + Techo Solar";
    }

    @Override
    protected Car aplicarDecoracion(Car car) {
        return new SunroofDecorator(car);
    }
}