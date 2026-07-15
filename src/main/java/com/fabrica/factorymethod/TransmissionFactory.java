package com.fabrica.factorymethod;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class TransmissionFactory {
    private static final Map<String, Supplier<Transmision>> REGISTRO = new HashMap<>();

    static {
        REGISTRO.put("manual", TransmisionManual::new);
        REGISTRO.put("automatica", TransmisionAutomatica::new);
        REGISTRO.put("cvt", TransmisionCVT::new);
    }

    private TransmissionFactory() {
    }

    public static void registrar(String tipo, Supplier<Transmision> creador) {
        REGISTRO.put(tipo.toLowerCase(), creador);
    }

    public static Transmision crear(String tipo) {
        Supplier<Transmision> creador = REGISTRO.get(tipo.toLowerCase());
        if (creador == null) {
            throw new IllegalArgumentException("Tipo de transmision no soportado: " + tipo);
        }
        return creador.get();
    }
}
