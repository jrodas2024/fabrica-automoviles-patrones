package com.fabrica.factorymethod;

public class VentanaNormal extends Ventana {
    public VentanaNormal() {
        super("Normales");
    }

    @Override
    public String obtenerDescripcion() {
        return "Ventanas Normales (transparentes)";
    }
}
