package com.fabrica.decorator;

import com.fabrica.builder.Car;

public class SunroofDecorator extends CarDecorator {
    public SunroofDecorator(Car carDecorado) {
        super(carDecorado);
    }

    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion() + "\n    + Techo Solar";
    }
}
