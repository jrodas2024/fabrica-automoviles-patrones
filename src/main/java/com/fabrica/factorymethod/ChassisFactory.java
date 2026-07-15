package com.fabrica.factorymethod;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class ChassisFactory {
    private static final Map<String, Supplier<Chasis>> REGISTRO = new HashMap<>();

    static {
        REGISTRO.put("sedan", ChasisSedan::new);
        REGISTRO.put("suv", ChasisSUV::new);
        REGISTRO.put("deportivo", ChasisDeportivo::new);
    }

    private ChassisFactory() {
    }

    public static void registrar(String tipo, Supplier<Chasis> creador) {
        REGISTRO.put(tipo.toLowerCase(), creador);
    }

    public static Chasis crear(String tipo) {
        Supplier<Chasis> creador = REGISTRO.get(tipo.toLowerCase());
        if (creador == null) {
            throw new IllegalArgumentException("Tipo de chasis no soportado: " + tipo);
        }
        return creador.get();
    }
}
