package com.fabrica.factorymethod;

public class MotorDiesel extends Motor {
    public MotorDiesel() {
        super("Diesel", 220);
    }

    @Override
    public String obtenerDescripcion() {
        return String.format("Motor Diesel (%d HP)", potencia);
    }
}
