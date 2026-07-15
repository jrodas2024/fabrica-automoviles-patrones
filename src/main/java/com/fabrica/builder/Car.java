package com.fabrica.builder;

import java.util.ArrayList;
import java.util.List;

import com.fabrica.factorymethod.Acabado;
import com.fabrica.factorymethod.Asiento;
import com.fabrica.factorymethod.Chasis;
import com.fabrica.factorymethod.Motor;
import com.fabrica.factorymethod.Transmision;
import com.fabrica.factorymethod.Ventana;
import com.fabrica.prototype.Prototype;
import com.fabrica.state.State;

public class Car implements Cloneable, Prototype<Car> {
    private String nombreCliente;
    private Motor motor;
    private Transmision transmision;
    private Chasis chasis;
    private List<Asiento> asientos;
    private Acabado acabado;
    private Ventana ventana;
    private String color;
    private State estado;

    public Car(State estadoInicial) {
        this.asientos = new ArrayList<>();
        this.estado = estadoInicial;
        this.color = "Sin pintar";
    }

    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }

    public Motor getMotor() { return motor; }
    public void setMotor(Motor motor) { this.motor = motor; }

    public Transmision getTransmision() { return transmision; }
    public void setTransmision(Transmision transmision) { this.transmision = transmision; }

    public Chasis getChasis() { return chasis; }
    public void setChasis(Chasis chasis) { this.chasis = chasis; }

    public List<Asiento> getAsientos() { return asientos; }
    public void setAsientos(List<Asiento> asientos) { this.asientos = asientos; }
    public void agregarAsiento(Asiento asiento) { this.asientos.add(asiento); }

    public Acabado getAcabado() { return acabado; }
    public void setAcabado(Acabado acabado) { this.acabado = acabado; }

    public Ventana getVentana() { return ventana; }
    public void setVentana(Ventana ventana) { this.ventana = ventana; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public State getEstado() { return estado; }
    public void setEstado(State estado) { this.estado = estado; }

    public void encender() { estado.encender(this); }
    public void apagar() { estado.apagar(this); }

    @Override
    public Car clonar() {
        try {
            Car clon = (Car) super.clone();
            clon.motor = (motor != null) ? motor.clonar() : null;
            clon.transmision = (transmision != null) ? transmision.clonar() : null;
            clon.chasis = (chasis != null) ? chasis.clonar() : null;
            clon.asientos = new ArrayList<>();
            for (Asiento a : asientos) {
                clon.asientos.add(a.clonar());
            }
            clon.acabado = (acabado != null) ? acabado.clonar() : null;
            clon.ventana = (ventana != null) ? ventana.clonar() : null;
            clon.estado = estado.clonar();
            return clon;
        } catch (CloneNotSupportedException ex) {
            throw new RuntimeException("Error al clonar el auto", ex);
        }
    }

    public String obtenerDescripcion() {
        StringBuilder sb = new StringBuilder();
        sb.append("Car [Cliente: ").append(nombreCliente != null ? nombreCliente : "N/A").append("]");
        sb.append("\n    Color: ").append(color);
        sb.append("\n    ").append(motor != null ? motor : "Motor: No instalado");
        sb.append("\n    ").append(transmision != null ? transmision : "Transmision: No instalada");
        sb.append("\n    ").append(chasis != null ? chasis : "Chasis: No instalado");
        if (!asientos.isEmpty()) {
            sb.append("\n    ").append(asientos.get(0));
        } else {
            sb.append("\n    Asientos: No instalados");
        }
        sb.append("\n    ").append(acabado != null ? acabado : "Acabado: No instalado");
        sb.append("\n    ").append(ventana != null ? ventana : "Ventanas: No instaladas");
        sb.append("\n    Estado: ").append(estado.getNombre());
        return sb.toString();
    }

    @Override
    public String toString() {
        return obtenerDescripcion();
    }
}
