package com.fabrica.factorymethod;

public class TransmisionManual extends Transmision {
    public TransmisionManual() {
        super("Manual", 6);
    }

    @Override
    public String obtenerDescripcion() {
        return String.format("Transmision Manual (%d velocidades)", marchas);
    }
}
