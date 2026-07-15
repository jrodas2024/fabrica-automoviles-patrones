package com.fabrica.factorymethod;

public class MotorGasolina extends Motor {
    public MotorGasolina() {
        super("Gasolina", 180);
    }

    @Override
    public String obtenerDescripcion() {
        return String.format("Motor a Gasolina (%d HP)", potencia);
    }
}
