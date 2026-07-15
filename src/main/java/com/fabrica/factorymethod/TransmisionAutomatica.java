package com.fabrica.factorymethod;

public class TransmisionAutomatica extends Transmision {
    public TransmisionAutomatica() {
        super("Automatica", 8);
    }

    @Override
    public String obtenerDescripcion() {
        return String.format("Transmision Automatica (%d velocidades)", marchas);
    }
}
