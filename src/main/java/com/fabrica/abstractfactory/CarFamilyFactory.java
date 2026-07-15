package com.fabrica.abstractfactory;

import com.fabrica.factorymethod.Acabado;
import com.fabrica.factorymethod.Asiento;
import com.fabrica.factorymethod.Chasis;
import com.fabrica.factorymethod.Motor;
import com.fabrica.factorymethod.Transmision;
import com.fabrica.factorymethod.Ventana;

/**
 * Define los componentes que debe proporcionar una familia de automóviles.
 *
 * Cada fábrica concreta crea piezas compatibles entre sí para construir
 * un automóvil económico, deportivo o de lujo.
 *
 * Patrón aplicado: Abstract Factory.
 */
public interface CarFamilyFactory {

    Motor crearMotor();

    Transmision crearTransmision();

    Chasis crearChasis();

    Asiento crearAsiento();

    Acabado crearAcabado();

    Ventana crearVentana();

    String obtenerColor();

    String obtenerNombreFamilia();
}