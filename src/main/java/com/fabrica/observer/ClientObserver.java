package com.fabrica.observer;

public class ClientObserver implements Observer {
    private final String nombre;

    public ClientObserver(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public void actualizar(String mensaje) {
        System.out.println("  [Observer " + nombre + "] Recibio: " + mensaje);
    }
}
