package com.fabrica.decorator;

import com.fabrica.builder.Car;
import com.fabrica.factorymethod.Acabado;
import com.fabrica.factorymethod.Asiento;
import com.fabrica.factorymethod.Chasis;
import com.fabrica.factorymethod.Motor;
import com.fabrica.factorymethod.Transmision;
import com.fabrica.factorymethod.Ventana;
import com.fabrica.state.State;

import java.util.List;

/**
 * Clase base para agregar accesorios a un automóvil
 * sin modificar directamente la clase Car.
 *
 * Patrón aplicado: Decorator.
 */
public abstract class CarDecorator extends Car {

    protected Car carDecorado;

    protected CarDecorator(Car carDecorado) {
        super(carDecorado.getEstado());
        this.carDecorado = carDecorado;
    }

    @Override
    public String getNombreCliente() {
        return carDecorado.getNombreCliente();
    }

    @Override
    public void setNombreCliente(String nombre) {
        carDecorado.setNombreCliente(nombre);
    }

    @Override
    public Motor getMotor() {
        return carDecorado.getMotor();
    }

    @Override
    public void setMotor(Motor motor) {
        carDecorado.setMotor(motor);
    }

    @Override
    public Transmision getTransmision() {
        return carDecorado.getTransmision();
    }

    @Override
    public void setTransmision(Transmision transmision) {
        carDecorado.setTransmision(transmision);
    }

    @Override
    public Chasis getChasis() {
        return carDecorado.getChasis();
    }

    @Override
    public void setChasis(Chasis chasis) {
        carDecorado.setChasis(chasis);
    }

    @Override
    public List<Asiento> getAsientos() {
        return carDecorado.getAsientos();
    }

    @Override
    public void setAsientos(List<Asiento> asientos) {
        carDecorado.setAsientos(asientos);
    }

    @Override
    public void agregarAsiento(Asiento asiento) {
        carDecorado.agregarAsiento(asiento);
    }

    @Override
    public Acabado getAcabado() {
        return carDecorado.getAcabado();
    }

    @Override
    public void setAcabado(Acabado acabado) {
        carDecorado.setAcabado(acabado);
    }

    @Override
    public Ventana getVentana() {
        return carDecorado.getVentana();
    }

    @Override
    public void setVentana(Ventana ventana) {
        carDecorado.setVentana(ventana);
    }

    @Override
    public String getColor() {
        return carDecorado.getColor();
    }

    @Override
    public void setColor(String color) {
        carDecorado.setColor(color);
    }

    @Override
    public State getEstado() {
        return carDecorado.getEstado();
    }

    @Override
    public void setEstado(State estado) {
        carDecorado.setEstado(estado);
    }

    @Override
    public void encender() {
        carDecorado.encender();
    }

    @Override
    public void apagar() {
        carDecorado.apagar();
    }

    @Override
    public String obtenerDescripcion() {
        return carDecorado.obtenerDescripcion();
    }

    /**
     * Crea nuevamente el accesorio sobre una copia
     * del automóvil decorado.
     */
    protected abstract Car aplicarDecoracion(Car car);

    /**
     * Clona el automóvil y mantiene los accesorios agregados.
     */
    @Override
    public Car clonar() {
        Car copiaBase = carDecorado.clonar();
        return aplicarDecoracion(copiaBase);
    }
}