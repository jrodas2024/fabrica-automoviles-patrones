package com.fabrica.factorymethod;

public abstract class Asiento implements Part, Cloneable {
    protected String material;
    protected String tipo;

    protected Asiento(String material, String tipo) {
        this.material = material;
        this.tipo = tipo;
    }

    public String getMaterial() { return material; }
    public String getTipo() { return tipo; }

    @Override
    public Asiento clonar() {
        try {
            return (Asiento) super.clone();
        } catch (CloneNotSupportedException ex) {
            throw new RuntimeException("Error al clonar asiento", ex);
        }
    }

    @Override
    public String toString() {
        return obtenerDescripcion();
    }
}
