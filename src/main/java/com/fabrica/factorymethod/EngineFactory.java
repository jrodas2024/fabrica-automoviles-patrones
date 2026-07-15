package com.fabrica.factorymethod;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class EngineFactory {
    private static final Map<String, Supplier<Motor>> REGISTRO = new HashMap<>();

    static {
        REGISTRO.put("gasolina", MotorGasolina::new);
        REGISTRO.put("diesel", MotorDiesel::new);
        REGISTRO.put("electrico", MotorElectrico::new);
    }

    private EngineFactory() {
    }

    public static void registrar(String tipo, Supplier<Motor> creador) {
        REGISTRO.put(tipo.toLowerCase(), creador);
    }

    public static Motor crear(String tipo) {
        Supplier<Motor> creador = REGISTRO.get(tipo.toLowerCase());
        if (creador == null) {
            throw new IllegalArgumentException("Tipo de motor no soportado: " + tipo);
        }
        return creador.get();
    }
}
