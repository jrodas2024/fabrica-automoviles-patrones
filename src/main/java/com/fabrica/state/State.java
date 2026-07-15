package com.fabrica.state;

import com.fabrica.builder.Car;

public interface State {
    void encender(Car car);
    void apagar(Car car);
    String getNombre();
    State clonar();
}
