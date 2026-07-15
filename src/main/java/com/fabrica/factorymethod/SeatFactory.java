package com.fabrica.factorymethod;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class SeatFactory {
    private static final Map<String, Supplier<Asiento>> REGISTRO = new HashMap<>();

    static {
        REGISTRO.put("cuero", AsientoCuero::new);
        REGISTRO.put("tela", AsientoTela::new);
        REGISTRO.put("deportivo", AsientoDeportivo::new);
    }

    private SeatFactory() {
    }

    public static void registrar(String tipo, Supplier<Asiento> creador) {
        REGISTRO.put(tipo.toLowerCase(), creador);
    }

    public static Asiento crear(String tipo) {
        Supplier<Asiento> creador = REGISTRO.get(tipo.toLowerCase());
        if (creador == null) {
            throw new IllegalArgumentException("Tipo de asiento no soportado: " + tipo);
        }
        return creador.get();
    }
}
