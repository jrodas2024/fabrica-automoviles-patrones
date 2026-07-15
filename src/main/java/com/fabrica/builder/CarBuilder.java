package com.fabrica.builder;

import java.util.ArrayList;

import com.fabrica.factorymethod.Acabado;
import com.fabrica.factorymethod.Asiento;
import com.fabrica.factorymethod.Chasis;
import com.fabrica.factorymethod.Motor;
import com.fabrica.factorymethod.Transmision;
import com.fabrica.factorymethod.Ventana;
import com.fabrica.memento.CarMemento;
import com.fabrica.state.OffState;
import com.fabrica.state.State;

public class CarBuilder {
    private Car car;
    private State estadoInicial;

    public CarBuilder() {
        this.estadoInicial = new OffState();
        this.car = new Car(estadoInicial);
    }

    public CarBuilder conEstadoInicial(State estado) {
        this.estadoInicial = estado;
        return this;
    }

    public void reiniciar() {
        this.car = new Car(estadoInicial);
    }

    public CarBuilder conNombreCliente(String nombre) {
        car.setNombreCliente(nombre);
        return this;
    }

    public CarBuilder conMotor(Motor motor) {
        System.out.println("    Instalando " + motor.obtenerDescripcion());
        car.setMotor(motor);
        return this;
    }

    public CarBuilder conTransmision(Transmision transmision) {
        System.out.println("    Instalando " + transmision.obtenerDescripcion());
        car.setTransmision(transmision);
        return this;
    }

    public CarBuilder conChasis(Chasis chasis) {
        System.out.println("    Instalando " + chasis.obtenerDescripcion());
        car.setChasis(chasis);
        return this;
    }

    public CarBuilder conAsientos(Asiento asiento, int cantidad) {
        car.setAsientos(new ArrayList<>());
        for (int i = 0; i < cantidad; i++) {
            car.agregarAsiento(asiento.clonar());
        }
        System.out.println(String.format("    Instalando %d %s", cantidad, asiento.obtenerDescripcion()));
        return this;
    }

    public CarBuilder conAcabado(Acabado acabado) {
        System.out.println("    Aplicando " + acabado.obtenerDescripcion());
        car.setAcabado(acabado);
        return this;
    }

    public CarBuilder conVentana(Ventana ventana) {
        System.out.println("    Instalando " + ventana.obtenerDescripcion());
        car.setVentana(ventana);
        return this;
    }

    public CarBuilder conColor(String color) {
        car.setColor(color);
        System.out.println("    Estableciendo color: " + color);
        return this;
    }

    public Car obtenerCar() {
        return car;
    }

    public Car construir() {
        return car;
    }
    public CarMemento guardar() {
        return new CarMemento(car);
    }

    public void restaurar(CarMemento memento) {
        this.car = memento.getInstantanea();
    }
}
