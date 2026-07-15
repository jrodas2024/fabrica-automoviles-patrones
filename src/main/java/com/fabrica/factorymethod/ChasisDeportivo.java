package com.fabrica.factorymethod;

public class ChasisDeportivo extends Chasis {
    public ChasisDeportivo() {
        super("Deportivo");
    }

    @Override
    public String obtenerDescripcion() {
        return "Chasis Deportivo (2 puertas, bajo perfil)";
    }
}
