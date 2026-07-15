package com.fabrica.observer;

/**
 * Define el comportamiento que deben tener los clientes
 * interesados en recibir notificaciones.
 */
public interface Observer {

    void actualizar(String mensaje);

    String getNombre();
}