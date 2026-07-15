package com.fabrica.decorator;

import com.fabrica.builder.Car;

public class GPSDecorator extends CarDecorator {
    public GPSDecorator(Car carDecorado) {
        super(carDecorado);
    }

    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion() + "\n    + Sistema de Navegacion GPS";
    }
}
