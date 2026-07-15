package com.fabrica.proxy;

import com.fabrica.builder.Car;
import com.fabrica.builder.CarBuilder;

public class VirtualProxy implements CarAccess {
    private RealCar realCar;
    private final String nombreCliente;
    private final String color;

    public VirtualProxy(String nombreCliente, String color) {
        this.nombreCliente = nombreCliente;
        this.color = color;
    }

    @Override
    public void encender() {
        if (realCar == null) {
            crearAuto();
        }
        realCar.encender();
    }

    @Override
    public void apagar() {
        if (realCar == null) {
            crearAuto();
        }
        realCar.apagar();
    }

    @Override
    public String getNombreCliente() {
        if (realCar == null) {
            return nombreCliente;
        }
        return realCar.getNombreCliente();
    }

    @Override
    public Car getCar() {
        if (realCar == null) {
            crearAuto();
        }
        return realCar.getCar();
    }

    private void crearAuto() {
        System.out.println("  [Proxy] Creando el auto por primera vez...");
        CarBuilder builder = new CarBuilder();
        builder.conNombreCliente(nombreCliente);
        builder.conColor(color);
        Car car = builder.obtenerCar();
        this.realCar = new RealCar(car);
        System.out.println("  [Proxy] Auto creado correctamente");
    }
}