package com.fabrica.decorator;

import com.fabrica.builder.Car;

/**
 * Agrega un sistema de sonido premium al automóvil.
 */
public class PremiumSoundDecorator extends CarDecorator {

    public PremiumSoundDecorator(Car carDecorado) {
        super(carDecorado);
    }

    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion()
                + "\n    + Sistema de Sonido Premium";
    }

    @Override
    protected Car aplicarDecoracion(Car car) {
        return new PremiumSoundDecorator(car);
    }
}