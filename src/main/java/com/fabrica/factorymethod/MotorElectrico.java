package com.fabrica.factorymethod;

public class MotorElectrico extends Motor {
    public MotorElectrico() {
        super("Electrico", 250);
    }

    @Override
    public String obtenerDescripcion() {
        return String.format("Motor Electrico (%d HP)", potencia);
    }
}
