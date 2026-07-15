package com.fabrica.decorator;

import com.fabrica.builder.Car;
import com.fabrica.state.State;
import com.fabrica.factorymethod.Acabado;
import com.fabrica.factorymethod.Asiento;
import com.fabrica.factorymethod.Chasis;
import com.fabrica.factorymethod.Motor;
import com.fabrica.factorymethod.Transmision;
import com.fabrica.factorymethod.Ventana;
import java.util.List;

public abstract class CarDecorator extends Car {
    protected Car carDecorado;

    protected CarDecorator(Car carDecorado) {
        super(null);
        this.carDecorado = carDecorado;
    }

    @Override
    public String getNombreCliente() { return carDecorado.getNombreCliente(); }
    @Override
    public void setNombreCliente(String nombre) { carDecorado.setNombreCliente(nombre); }

    @Override
    public Motor getMotor() { return carDecorado.getMotor(); }
    @Override
    public Transmision getTransmision() { return carDecorado.getTransmision(); }
    @Override
    public Chasis getChasis() { return carDecorado.getChasis(); }
    @Override
    public List<Asiento> getAsientos() { return carDecorado.getAsientos(); }
    @Override
    public Acabado getAcabado() { return carDecorado.getAcabado(); }
    @Override
    public Ventana getVentana() { return carDecorado.getVentana(); }
    @Override
    public String getColor() { return carDecorado.getColor(); }
    @Override
    public void setColor(String color) { carDecorado.setColor(color); }
    @Override
    public State getEstado() { return carDecorado.getEstado(); }
    @Override
    public void setEstado(State estado) { carDecorado.setEstado(estado); }
    @Override
    public void encender() { carDecorado.encender(); }
    @Override
    public void apagar() { carDecorado.apagar(); }

    @Override
    public String obtenerDescripcion() {
        return carDecorado.obtenerDescripcion();
    }
}
