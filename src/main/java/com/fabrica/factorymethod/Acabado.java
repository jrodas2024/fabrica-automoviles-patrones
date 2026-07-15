package com.fabrica.factorymethod;

public abstract class Acabado implements Part, Cloneable {
    protected String tipo;

    protected Acabado(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() { return tipo; }

    @Override
    public Acabado clonar() {
        try {
            return (Acabado) super.clone();
        } catch (CloneNotSupportedException ex) {
            throw new RuntimeException("Error al clonar acabado", ex);
        }
    }

    @Override
    public String toString() {
        return obtenerDescripcion();
    }
}
