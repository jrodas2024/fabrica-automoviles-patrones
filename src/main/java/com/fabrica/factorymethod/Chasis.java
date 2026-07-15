package com.fabrica.factorymethod;

public abstract class Chasis implements Part, Cloneable {
    protected String tipo;

    protected Chasis(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() { return tipo; }

    @Override
    public Chasis clonar() {
        try {
            return (Chasis) super.clone();
        } catch (CloneNotSupportedException ex) {
            throw new RuntimeException("Error al clonar chasis", ex);
        }
    }

    @Override
    public String toString() {
        return obtenerDescripcion();
    }
}
