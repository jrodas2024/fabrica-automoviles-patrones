package com.fabrica.factorymethod;

public abstract class Ventana implements Part, Cloneable {
    protected String tipo;

    protected Ventana(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() { return tipo; }

    @Override
    public Ventana clonar() {
        try {
            return (Ventana) super.clone();
        } catch (CloneNotSupportedException ex) {
            throw new RuntimeException("Error al clonar ventana", ex);
        }
    }

    @Override
    public String toString() {
        return obtenerDescripcion();
    }
}
