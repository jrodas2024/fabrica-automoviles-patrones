package com.fabrica.factorymethod;

public class ChasisSedan extends Chasis {
    public ChasisSedan() {
        super("Sedan");
    }

    @Override
    public String obtenerDescripcion() {
        return "Chasis Sedan (4 puertas, compacto)";
    }
}
