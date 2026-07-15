package com.fabrica.factorymethod;

public class TransmisionCVT extends Transmision {
    public TransmisionCVT() {
        super("CVT", 0);
    }

    @Override
    public String obtenerDescripcion() {
        return "Transmision CVT (variacion continua)";
    }
}
