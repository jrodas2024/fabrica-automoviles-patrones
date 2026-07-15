package com.fabrica.factorymethod;

public class AcabadoPremium extends Acabado {
    public AcabadoPremium() {
        super("Premium");
    }

    @Override
    public String obtenerDescripcion() {
        return "Acabado Premium (capa ceramica)";
    }
}
