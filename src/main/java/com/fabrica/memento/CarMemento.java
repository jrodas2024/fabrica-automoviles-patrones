package com.fabrica.memento;

import com.fabrica.builder.Car;

/**
 * Almacena una copia de la configuración del automóvil.
 *
 * El estado interno no se modifica después de haber sido guardado.
 */
public class CarMemento {

    private final Car instantanea;

    public CarMemento(Car car) {
        this.instantanea = car.clonar();
    }

    /**
     * Devuelve una copia del estado guardado.
     *
     * @return Configuración almacenada del automóvil.
     */
    public Car getInstantanea() {
        return instantanea.clonar();
    }
}