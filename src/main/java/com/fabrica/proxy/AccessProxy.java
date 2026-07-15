package com.fabrica.proxy;

import com.fabrica.builder.Car;

public class AccessProxy implements CarAccess {
    private final RealCar realCar;
    private final String usuario;

    public AccessProxy(RealCar realCar, String usuario) {
        this.realCar = realCar;
        this.usuario = usuario;
    }

    @Override
    public void encender() {
        if (tienePermiso()) {
            System.out.println("  [Proxy] Usuario " + usuario + " tiene permiso. Encendiendo...");
            realCar.encender();
        } else {
            System.out.println("  [Proxy] ACCESO DENEGADO: Usuario " + usuario + " no tiene permiso para encender");
        }
    }

    @Override
    public void apagar() {
        if (tienePermiso()) {
            System.out.println("  [Proxy] Usuario " + usuario + " tiene permiso. Apagando...");
            realCar.apagar();
        } else {
            System.out.println("  [Proxy] ACCESO DENEGADO: Usuario " + usuario + " no tiene permiso para apagar");
        }
    }

    @Override
    public String getNombreCliente() {
        return realCar.getNombreCliente();
    }

    @Override
    public Car getCar() {
        return realCar.getCar();
    }

    private boolean tienePermiso() {
        return "Admin".equals(usuario) ||
                "Propietario".equals(usuario) ||
                "Gerente".equals(usuario);
    }
}