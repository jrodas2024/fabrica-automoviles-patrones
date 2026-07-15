package com.fabrica.factorymethod;

public class AsientoCuero extends Asiento {
    public AsientoCuero() {
        super("Cuero", "Premium");
    }

    @Override
    public String obtenerDescripcion() {
        return "Asientos de Cuero Premium";
    }
}
