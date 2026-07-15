package com.fabrica.singleton;

import java.util.ArrayList;
import java.util.List;

import com.fabrica.builder.Car;
import com.fabrica.builder.CarBuilder;

public class CarFactory {
    private static CarFactory instancia;
    private final CarNotifier notificador;
    private final List<Car> autosProducidos;
    private Car ultimaConfiguracion;

    private CarFactory() {
        this.notificador = new CarNotifier();
        this.autosProducidos = new ArrayList<>();
    }

    public static CarFactory obtenerInstancia() {
        if (instancia == null) {
            instancia = new CarFactory();
        }
        return instancia;
    }

    public CarNotifier getNotificador() {
        return notificador;
    }

    public Car producirCar(String nombreCliente, CarBuilder constructor) {
        System.out.println("\n  --- Fabricando auto para " + nombreCliente + " ---");
        constructor.conNombreCliente(nombreCliente);
        Car car = constructor.obtenerCar();
        autosProducidos.add(car);
        ultimaConfiguracion = car.clonar();
        String mensaje = "Automovil completado para " + nombreCliente;
        System.out.println("  " + mensaje);
        notificador.notificarObservadores(mensaje);
        return car;
    }

    public Car getUltimaConfiguracion() {
        if (ultimaConfiguracion != null) {
            return ultimaConfiguracion.clonar();
        }
        return null;
    }

    public void listarAutosProducidos() {
        System.out.println("\n  --- Autos producidos (" + autosProducidos.size() + ") ---");
        for (int i = 0; i < autosProducidos.size(); i++) {
            Car c = autosProducidos.get(i);
            System.out.println("    " + (i + 1) + ". " + c.getNombreCliente() + " - " + c.getColor());
        }
    }

    public List<Car> getAutosProducidos() {
        return new ArrayList<>(autosProducidos);
    }
}
