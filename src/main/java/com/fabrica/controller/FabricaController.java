package com.fabrica.controller;

import com.fabrica.abstractfactory.CarFamilyFactory;
import com.fabrica.abstractfactory.EconomyCarFactory;
import com.fabrica.abstractfactory.LuxuryCarFactory;
import com.fabrica.abstractfactory.SportCarFactory;
import com.fabrica.builder.Car;
import com.fabrica.builder.CarBuilder;
import com.fabrica.memento.Caretaker;
import com.fabrica.observer.ClientObserver;
import com.fabrica.singleton.CarFactory;

import java.util.Scanner;

/**
 * Coordina las acciones seleccionadas desde el menú principal.
 *
 * Esta clase conecta la interfaz de consola con las clases
 * encargadas de aplicar los patrones de diseño.
 */
public class FabricaController {

    private final Scanner scanner;
    private final CarFactory fabrica;
    private final Caretaker historial;

    private CarBuilder constructorActual;
    private Car autoActual;

    /**
     * Inicializa el controlador con la entrada de datos del programa.
     *
     * @param scanner objeto utilizado para leer las opciones del usuario
     */
    public FabricaController(Scanner scanner) {
        this.scanner = scanner;
        this.fabrica = CarFactory.obtenerInstancia();
        this.historial = new Caretaker();
    }

    /**
     * Construye un automóvil según la familia seleccionada.
     *
     * La familia determina un conjunto de piezas compatibles.
     * Después, el Builder ensambla el automóvil paso a paso.
     */
    public void crearAutomovil() {
        System.out.println("\n=========================================");
        System.out.println("          CREAR NUEVO AUTOMÓVIL");
        System.out.println("=========================================");

        String nombreCliente = leerTextoNoVacio(
                "Ingrese el nombre del cliente: "
        );

        CarFamilyFactory fabricaFamilia = seleccionarFamilia();

        if (fabricaFamilia == null) {
            System.out.println("No se pudo seleccionar la familia.");
            return;
        }

        constructorActual = new CarBuilder();
        historial.limpiar();

        System.out.println(
                "\nConstruyendo automóvil de la familia "
                        + fabricaFamilia.obtenerNombreFamilia() + "..."
        );

        // Se guarda la configuración inicial antes de instalar las piezas.
        historial.guardar(constructorActual.guardar());

        constructorActual.conNombreCliente(nombreCliente);
        historial.guardar(constructorActual.guardar());

        constructorActual.conMotor(
                fabricaFamilia.crearMotor()
        );
        historial.guardar(constructorActual.guardar());

        constructorActual.conTransmision(
                fabricaFamilia.crearTransmision()
        );
        historial.guardar(constructorActual.guardar());

        constructorActual.conChasis(
                fabricaFamilia.crearChasis()
        );
        historial.guardar(constructorActual.guardar());

        constructorActual.conAsientos(
                fabricaFamilia.crearAsiento(),
                obtenerCantidadAsientos(fabricaFamilia)
        );
        historial.guardar(constructorActual.guardar());

        constructorActual.conAcabado(
                fabricaFamilia.crearAcabado()
        );
        historial.guardar(constructorActual.guardar());

        constructorActual.conVentana(
                fabricaFamilia.crearVentana()
        );
        historial.guardar(constructorActual.guardar());

        constructorActual.conColor(
                fabricaFamilia.obtenerColor()
        );
        historial.guardar(constructorActual.guardar());

        autoActual = fabrica.registrarAutoEnProceso(
                nombreCliente,
                constructorActual
        );

        // El cliente queda registrado para recibir el aviso de finalización.
        fabrica.getNotificador().registrarObservador(
                new ClientObserver(nombreCliente)
        );

        System.out.println("\nAutomóvil creado correctamente.");
        System.out.println(autoActual.obtenerDescripcion());

        System.out.println(
                "\nLa fabricación continúa pendiente de finalización."
        );
    }

    /**
     * Permite seleccionar una familia de componentes compatibles.
     *
     * @return fábrica correspondiente a la opción seleccionada
     */
    private CarFamilyFactory seleccionarFamilia() {
        while (true) {
            System.out.println("\nSeleccione la familia del automóvil:");
            System.out.println("1. Económico");
            System.out.println("2. Deportivo");
            System.out.println("3. Lujo");
            System.out.println("0. Cancelar");
            System.out.print("Opción: ");

            int opcion = leerEntero();

            switch (opcion) {
                case 1:
                    return new EconomyCarFactory();

                case 2:
                    return new SportCarFactory();

                case 3:
                    return new LuxuryCarFactory();

                case 0:
                    System.out.println("Creación cancelada.");
                    return null;

                default:
                    System.out.println("Seleccione una opción válida.");
            }
        }
    }

    /**
     * Define la cantidad de asientos según la familia seleccionada.
     *
     * @param fabricaFamilia familia seleccionada para el automóvil
     * @return cantidad de asientos
     */
    private int obtenerCantidadAsientos(
            CarFamilyFactory fabricaFamilia
    ) {
        String familia = fabricaFamilia.obtenerNombreFamilia();

        if ("Deportivo".equalsIgnoreCase(familia)) {
            return 2;
        }

        return 5;
    }

    /**
     * Lee un número entero y evita que el programa falle
     * cuando el usuario escribe un valor no numérico.
     *
     * @return número ingresado
     */
    private int leerEntero() {
        while (!scanner.hasNextInt()) {
            System.out.print("Ingrese un número válido: ");
            scanner.nextLine();
        }

        int numero = scanner.nextInt();
        scanner.nextLine();

        return numero;
    }

    /**
     * Solicita texto hasta que el usuario ingrese un valor válido.
     *
     * @param mensaje texto que se mostrará al usuario
     * @return texto ingresado sin espacios adicionales
     */
    private String leerTextoNoVacio(String mensaje) {
        String texto;

        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println(
                        "El valor ingresado no puede estar vacío."
                );
            }
        } while (texto.isEmpty());

        return texto;
    }
    /**
     * Crea un nuevo automóvil a partir de la última configuración terminada.
     *
     * Se aplica Prototype para copiar todas las piezas y características
     * del automóvil anterior sin volver a construirlo desde cero.
     */
    public void duplicarUltimaConfiguracion() {

        Car copia = fabrica.getUltimaConfiguracion();

        if (copia == null) {
            System.out.println(
                    "\nNo existe una configuración previa para duplicar."
            );
            return;
        }

        System.out.println("\n=========================================");
        System.out.println("       DUPLICAR CONFIGURACIÓN");
        System.out.println("=========================================");

        String nuevoCliente = leerTextoNoVacio(
                "Ingrese el nombre del nuevo cliente: "
        );

        copia.setNombreCliente(nuevoCliente);

        constructorActual = new CarBuilder();

        constructorActual
                .conNombreCliente(nuevoCliente)
                .conMotor(copia.getMotor())
                .conTransmision(copia.getTransmision())
                .conChasis(copia.getChasis())
                .conAsientos(
                        copia.getAsientos().get(0),
                        copia.getAsientos().size()
                )
                .conAcabado(copia.getAcabado())
                .conVentana(copia.getVentana())
                .conColor(copia.getColor());

        autoActual = fabrica.registrarAutoEnProceso(
                nuevoCliente,
                constructorActual
        );

        historial.limpiar();
        historial.guardar(constructorActual.guardar());

        fabrica.getNotificador().registrarObservador(
                new ClientObserver(nuevoCliente)
        );

        System.out.println(
                "\nLa configuración fue duplicada correctamente."
        );

        System.out.println(autoActual.obtenerDescripcion());

        System.out.println(
                "\nEl automóvil duplicado quedó pendiente de finalización."
        );
    }

    public void agregarAccesorios() {
        System.out.println(
                "\n[En desarrollo] Agregar accesorios."
        );
    }

    public void cambiarEstado() {
        System.out.println(
                "\n[En desarrollo] Cambiar estado del automóvil."
        );
    }

    public void deshacerUltimoCambio() {
        System.out.println(
                "\n[En desarrollo] Deshacer último cambio."
        );
    }

    public void verAutomoviles() {
        fabrica.listarAutosProducidos();
    }

    public void finalizarYNotificar() {
        if (autoActual == null) {
            System.out.println(
                    "\nNo existe un automóvil en proceso para finalizar."
            );
            return;
        }

        boolean finalizado = fabrica.finalizarFabricacion(autoActual);

        if (finalizado) {
            autoActual = null;
            constructorActual = null;
            historial.limpiar();
        }
    }
}