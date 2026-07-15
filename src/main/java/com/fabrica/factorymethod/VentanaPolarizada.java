package com.fabrica.factorymethod;

public class VentanaPolarizada extends Ventana {
    public VentanaPolarizada() {
        super("Polarizadas");
    }

    @Override
    public String obtenerDescripcion() {
        return "Ventanas Polarizadas (tinte oscuro)";
    }
}
