package com.fabrica.factorymethod;

public abstract class Motor implements Part, Cloneable {
    protected String tipo;
    protected int potencia;

    protected Motor(String tipo, int potencia) {
        this.tipo = tipo;
        this.potencia = potencia;
    }

    public String getTipo() { return tipo; }
    public int getPotencia() { return potencia; }

    @Override
    public Motor clonar() {
        try {
            return (Motor) super.clone();
        } catch (CloneNotSupportedException ex) {
            throw new RuntimeException("Error al clonar motor", ex);
        }
    }

    @Override
    public String toString() {
        return obtenerDescripcion();
    }
}
