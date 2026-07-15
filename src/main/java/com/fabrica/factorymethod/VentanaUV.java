package com.fabrica.factorymethod;

public class VentanaUV extends Ventana {
    public VentanaUV() {
        super("Polarizadas UV");
    }

    @Override
    public String obtenerDescripcion() {
        return "Ventanas Polarizadas UV (proteccion solar)";
    }
}
