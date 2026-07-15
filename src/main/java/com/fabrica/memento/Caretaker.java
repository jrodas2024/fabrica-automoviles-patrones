package com.fabrica.memento;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Administra el historial de configuraciones del automóvil.
 *
 * Permite guardar diferentes estados y regresar a una
 * configuración anterior.
 *
 * Patrón aplicado: Memento.
 */
public class Caretaker {

    private final Deque<CarMemento> historial;

    public Caretaker() {
        historial = new ArrayDeque<>();
    }

    /**
     * Guarda una nueva configuración en el historial.
     *
     * @param memento Estado del automóvil que será almacenado.
     */
    public void guardar(CarMemento memento) {

        if (memento != null) {
            historial.push(memento);
        }
    }

    /**
     * Elimina el estado actual y devuelve la configuración anterior.
     *
     * @return Estado anterior o null si no existen suficientes cambios.
     */
    public CarMemento deshacer() {

        if (historial.size() <= 1) {
            return null;
        }

        // Se elimina el estado actual.
        historial.pop();

        // Se devuelve el estado que ahora queda como anterior.
        return historial.peek();
    }

    /**
     * Consulta la configuración actual sin eliminarla.
     */
    public CarMemento consultar() {
        return historial.peek();
    }

    /**
     * Devuelve la cantidad de configuraciones almacenadas.
     */
    public int getCantidad() {
        return historial.size();
    }

    /**
     * Elimina todos los estados guardados.
     */
    public void limpiar() {
        historial.clear();
    }
}