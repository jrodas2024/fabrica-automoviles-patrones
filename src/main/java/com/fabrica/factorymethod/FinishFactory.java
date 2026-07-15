package com.fabrica.factorymethod;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class FinishFactory {
    private static final Map<String, Supplier<Acabado>> REGISTRO = new HashMap<>();

    static {
        REGISTRO.put("mate", AcabadoMate::new);
        REGISTRO.put("brillante", AcabadoBrillante::new);
        REGISTRO.put("premium", AcabadoPremium::new);
    }

    private FinishFactory() {
    }

    public static void registrar(String tipo, Supplier<Acabado> creador) {
        REGISTRO.put(tipo.toLowerCase(), creador);
    }

    public static Acabado crear(String tipo) {
        Supplier<Acabado> creador = REGISTRO.get(tipo.toLowerCase());
        if (creador == null) {
            throw new IllegalArgumentException("Tipo de acabado no soportado: " + tipo);
        }
        return creador.get();
    }
}
