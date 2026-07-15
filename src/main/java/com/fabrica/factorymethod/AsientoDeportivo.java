package com.fabrica.factorymethod;

public class AsientoDeportivo extends Asiento {
    public AsientoDeportivo() {
        super("Alcantara", "Deportivo");
    }

    @Override
    public String obtenerDescripcion() {
        return "Asientos Deportivos de Alcantara";
    }
}
