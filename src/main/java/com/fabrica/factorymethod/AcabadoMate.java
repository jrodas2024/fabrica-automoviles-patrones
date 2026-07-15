package com.fabrica.factorymethod;

public class AcabadoMate extends Acabado {
    public AcabadoMate() {
        super("Mate");
    }

    @Override
    public String obtenerDescripcion() {
        return "Acabado Mate (sin brillo)";
    }
}
