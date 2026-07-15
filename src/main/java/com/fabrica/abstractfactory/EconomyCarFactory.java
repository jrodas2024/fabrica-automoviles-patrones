package com.fabrica.abstractfactory;

import com.fabrica.factorymethod.Acabado;
import com.fabrica.factorymethod.Asiento;
import com.fabrica.factorymethod.Chasis;
import com.fabrica.factorymethod.ChassisFactory;
import com.fabrica.factorymethod.EngineFactory;
import com.fabrica.factorymethod.FinishFactory;
import com.fabrica.factorymethod.Motor;
import com.fabrica.factorymethod.SeatFactory;
import com.fabrica.factorymethod.Transmision;
import com.fabrica.factorymethod.TransmissionFactory;
import com.fabrica.factorymethod.Ventana;
import com.fabrica.factorymethod.WindowFactory;

/**
 * Crea una familia de componentes orientada a un automóvil económico.
 *
 * Los componentes se obtienen mediante las fábricas de piezas existentes.
 */
public class EconomyCarFactory implements CarFamilyFactory {

    @Override
    public Motor crearMotor() {
        return EngineFactory.crear("gasolina");
    }

    @Override
    public Transmision crearTransmision() {
        return TransmissionFactory.crear("manual");
    }

    @Override
    public Chasis crearChasis() {
        return ChassisFactory.crear("sedan");
    }

    @Override
    public Asiento crearAsiento() {
        return SeatFactory.crear("tela");
    }

    @Override
    public Acabado crearAcabado() {
        return FinishFactory.crear("mate");
    }

    @Override
    public Ventana crearVentana() {
        return WindowFactory.crear("normales");
    }

    @Override
    public String obtenerColor() {
        return "Azul";
    }

    @Override
    public String obtenerNombreFamilia() {
        return "Económico";
    }
}