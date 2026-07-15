package com.fabrica.factorymethod;

public class AcabadoBrillante extends Acabado {
    public AcabadoBrillante() {
        super("Brillante");
    }

    @Override
    public String obtenerDescripcion() {
        return "Acabado Brillante (alto brillo)";
    }
}
