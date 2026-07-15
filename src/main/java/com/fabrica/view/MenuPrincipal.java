package com.fabrica.view;

public class MenuPrincipal {

    public void mostrar() {
        System.out.println("""
                
                =========================================
                       FÁBRICA DE AUTOMÓVILES
                =========================================
                1. Crear nuevo automóvil
                2. Duplicar última configuración
                3. Agregar accesorios
                4. Cambiar estado del automóvil
                5. Deshacer último cambio
                6. Ver automóviles fabricados
                7. Finalizar fabricación y notificar
                8. Demostrar Proxy
                0. Salir
                =========================================
                Seleccione una opción:
                """);
    }
}