package com.fabrica.singleton;

import java.util.ArrayList;
import java.util.List;

import com.fabrica.observer.Observer;

public class CarNotifier {
    private final List<Observer> observadores;

    public CarNotifier() {
        this.observadores = new ArrayList<>();
    }

    public void registrarObservador(Observer observador) {
        observadores.add(observador);
        System.out.println("  Cliente " + observador.getNombre() + " registrado como observer");
    }

    public void eliminarObservador(Observer observador) {
        observadores.remove(observador);
    }

    public void notificarObservadores(String mensaje) {
        for (Observer observador : observadores) {
            observador.actualizar(mensaje);
        }
    }

    public List<Observer> getObservadores() {
        return new ArrayList<>(observadores);
    }
}
