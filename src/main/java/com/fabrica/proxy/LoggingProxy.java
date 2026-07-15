package com.fabrica.proxy;

import com.fabrica.builder.Car;
import java.time.LocalDateTime;

public class LoggingProxy implements CarAccess {
    private final RealCar realCar;

    public LoggingProxy(RealCar realCar) {
        this.realCar = realCar;
    }

    @Override
    public void encender() {
        System.out.println("  [LOG] " + LocalDateTime.now() + " - Intento de encender auto");
        realCar.encender();
        System.out.println("  [LOG] " + LocalDateTime.now() + " - Auto encendido");
    }

    @Override
    public void apagar() {
        System.out.println("  [LOG] " + LocalDateTime.now() + " - Intento de apagar auto");
        realCar.apagar();
        System.out.println("  [LOG] " + LocalDateTime.now() + " - Auto apagado");
    }

    @Override
    public String getNombreCliente() {
        return realCar.getNombreCliente();
    }

    @Override
    public Car getCar() {
        return realCar.getCar();
    }
}