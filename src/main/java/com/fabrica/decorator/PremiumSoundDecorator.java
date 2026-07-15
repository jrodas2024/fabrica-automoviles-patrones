package com.fabrica.decorator;

import com.fabrica.builder.Car;

public class PremiumSoundDecorator extends CarDecorator {
    public PremiumSoundDecorator(Car carDecorado) {
        super(carDecorado);
    }

    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion() + "\n    + Sistema de Sonido Premium";
    }
}
