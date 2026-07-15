package com.fabrica.factorymethod;

public class ChasisSUV extends Chasis {
    public ChasisSUV() {
        super("SUV");
    }

    @Override
    public String obtenerDescripcion() {
        return "Chasis SUV (todo terreno, elevado)";
    }
}
