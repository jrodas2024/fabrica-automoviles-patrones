package com.fabrica.memento;

import java.util.ArrayDeque;
import java.util.Deque;

public class Caretaker {
    private final Deque<CarMemento> historial = new ArrayDeque<>();

    public void guardar(CarMemento memento) {
        historial.push(memento);
    }

    public CarMemento deshacer() {
        if (!historial.isEmpty()) {
            return historial.pop();
        }
        return null;
    }

    public CarMemento consultar() {
        return historial.peek();
    }

    public int getCantidad() {
        return historial.size();
    }

    public void limpiar() {
        historial.clear();
    }
}
