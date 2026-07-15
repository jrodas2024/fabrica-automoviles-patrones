package com.fabrica.factorymethod;

public class AsientoTela extends Asiento {
    public AsientoTela() {
        super("Tela", "Estandar");
    }

    @Override
    public String obtenerDescripcion() {
        return "Asientos de Tela Estandar";
    }
}
