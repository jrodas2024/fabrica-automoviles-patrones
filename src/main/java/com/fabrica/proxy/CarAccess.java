package com.fabrica.proxy;

import com.fabrica.builder.Car;

public interface CarAccess {
    void encender();
    void apagar();
    String getNombreCliente();
    Car getCar();
}