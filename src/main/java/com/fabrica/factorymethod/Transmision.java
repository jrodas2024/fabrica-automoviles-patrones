package com.fabrica.factorymethod;

public abstract class Transmision implements Part, Cloneable {
    protected String tipo;
    protected int marchas;

    protected Transmision(String tipo, int marchas) {
        this.tipo = tipo;
        this.marchas = marchas;
    }

    public String getTipo() { return tipo; }
    public int getMarchas() { return marchas; }

    @Override
    public Transmision clonar() {
        try {
            return (Transmision) super.clone();
        } catch (CloneNotSupportedException ex) {
            throw new RuntimeException("Error al clonar transmision", ex);
        }
    }

    @Override
    public String toString() {
        return obtenerDescripcion();
    }
}
