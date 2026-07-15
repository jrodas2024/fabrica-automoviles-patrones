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
 * Crea una familia de componentes orientada a un automóvil de lujo.
 */
public class LuxuryCarFactory implements CarFamilyFactory {

    @Override
    public Motor crearMotor() {
        return EngineFactory.crear("electrico");
    }

    @Override
    public Transmision crearTransmision() {
        return TransmissionFactory.crear("cvt");
    }

    @Override
    public Chasis crearChasis() {
        return ChassisFactory.crear("suv");
    }

    @Override
    public Asiento crearAsiento() {
        return SeatFactory.crear("cuero");
    }

    @Override
    public Acabado crearAcabado() {
        return FinishFactory.crear("premium");
    }

    @Override
    public Ventana crearVentana() {
        return WindowFactory.crear("polarizadas");
    }

    @Override
    public String obtenerColor() {
        return "Negro";
    }

    @Override
    public String obtenerNombreFamilia() {
        return "Lujo";
    }
}