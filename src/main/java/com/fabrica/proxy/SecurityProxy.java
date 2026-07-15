package com.fabrica.proxy;

import com.fabrica.builder.Car;
import java.time.LocalDateTime;

public class SecurityProxy implements CarAccess {
    private final RealCar realCar;
    private final String usuario;

    public SecurityProxy(RealCar realCar, String usuario) {
        this.realCar = realCar;
        this.usuario = usuario;
    }

    @Override
    public void encender() {
        System.out.println("  [LOG] " + LocalDateTime.now() + " - Usuario " + usuario + " intenta encender");
        if (tienePermiso()) {
            System.out.println("  [Proxy] ACCESO PERMITIDO a " + usuario);
            realCar.encender();
        } else {
            System.out.println("  [Proxy] ACCESO DENEGADO a " + usuario);
        }
        System.out.println("  [LOG] " + LocalDateTime.now() + " - Operacion completada");
    }

    @Override
    public void apagar() {
        System.out.println("  [LOG] " + LocalDateTime.now() + " - Usuario " + usuario + " intenta apagar");
        if (tienePermiso()) {
            System.out.println("  [Proxy] ACCESO PERMITIDO a " + usuario);
            realCar.apagar();
        } else {
            System.out.println("  [Proxy] ACCESO DENEGADO a " + usuario);
        }
        System.out.println("  [LOG] " + LocalDateTime.now() + " - Operacion completada");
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