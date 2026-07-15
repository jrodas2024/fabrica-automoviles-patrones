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
import com.fabrica.decorator.GPSDecorator;
import com.fabrica.decorator.PremiumSoundDecorator;
import com.fabrica.decorator.SunroofDecorator;
import com.fabrica.memento.CarMemento;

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
     * Duplica la última configuración terminada mediante Prototype.
     *
     * La copia conserva sus piezas, estado y accesorios, pero se asigna
     * a un cliente diferente y queda registrada como automóvil en proceso.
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

        autoActual = fabrica.registrarAutoEnProceso(copia);

        constructorActual = null;

        historial.limpiar();
        historial.guardar(new CarMemento(autoActual));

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

    /**
     * Permite agregar accesorios al automóvil que se encuentra en proceso.
     *
     * Cada accesorio se incorpora mediante Decorator, sin modificar
     * directamente la clase Car.
     */
    public void agregarAccesorios() {

        if (autoActual == null) {
            System.out.println(
                    "\nNo existe un automóvil en proceso para agregar accesorios."
            );
            return;
        }

        int opcion;

        do {
            System.out.println("\n=========================================");
            System.out.println("          AGREGAR ACCESORIOS");
            System.out.println("=========================================");
            System.out.println("1. Sistema GPS");
            System.out.println("2. Sistema de sonido premium");
            System.out.println("3. Techo solar");
            System.out.println("0. Finalizar selección");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            Car autoAnterior = autoActual;

            switch (opcion) {
                case 1 -> {
                    autoActual = new GPSDecorator(autoActual);
                    fabrica.actualizarAutoEnProceso(
                            autoAnterior,
                            autoActual
                    );
                    System.out.println(
                            "Sistema GPS agregado correctamente."
                    );
                }

                case 2 -> {
                    autoActual = new PremiumSoundDecorator(autoActual);
                    fabrica.actualizarAutoEnProceso(
                            autoAnterior,
                            autoActual
                    );
                    System.out.println(
                            "Sistema de sonido premium agregado correctamente."
                    );
                }

                case 3 -> {
                    autoActual = new SunroofDecorator(autoActual);
                    fabrica.actualizarAutoEnProceso(
                            autoAnterior,
                            autoActual
                    );
                    System.out.println(
                            "Techo solar agregado correctamente."
                    );
                }

                case 0 -> System.out.println(
                        "Selección de accesorios finalizada."
                );

                default -> System.out.println(
                        "Seleccione una opción válida."
                );
            }

        } while (opcion != 0);

        System.out.println("\nConfiguración actual del automóvil:");
        System.out.println(autoActual.obtenerDescripcion());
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