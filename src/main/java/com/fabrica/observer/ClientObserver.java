package com.fabrica.observer;

import com.fabrica.observer.Observer;

/**
 * Representa a un cliente que desea conocer cuándo termina
 * la fabricación de su automóvil.
 */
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
        System.out.println(
                "[Notificación para " + nombre + "] " + mensaje
        );
    }
}