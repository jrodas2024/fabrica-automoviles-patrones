package com.fabrica.factorymethod;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class WindowFactory {
    private static final Map<String, Supplier<Ventana>> REGISTRO = new HashMap<>();

    static {
        REGISTRO.put("polarizadas", VentanaPolarizada::new);
        REGISTRO.put("normales", VentanaNormal::new);
        REGISTRO.put("uv", VentanaUV::new);
    }

    private WindowFactory() {
    }

    public static void registrar(String tipo, Supplier<Ventana> creador) {
        REGISTRO.put(tipo.toLowerCase(), creador);
    }

    public static Ventana crear(String tipo) {
        Supplier<Ventana> creador = REGISTRO.get(tipo.toLowerCase());
        if (creador == null) {
            throw new IllegalArgumentException("Tipo de ventana no soportado: " + tipo);
        }
        return creador.get();
    }
}
