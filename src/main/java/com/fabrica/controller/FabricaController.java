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
import com.fabrica.proxy.AccessProxy;
import com.fabrica.proxy.LoggingProxy;
import com.fabrica.proxy.RealCar;
import com.fabrica.proxy.SecurityProxy;
import com.fabrica.proxy.VirtualProxy;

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
     * Solicita un texto válido para el nombre del cliente.
     *
     * No permite valores vacíos ni nombres formados únicamente
     * por números.
     *
     * @param mensaje texto que se mostrará al usuario
     * @return nombre ingresado correctamente
     */
    private String leerTextoNoVacio(String mensaje) {

        String texto;

        while (true) {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println(
                        "El nombre no puede estar vacío."
                );
                continue;
            }

            if (!texto.matches("[\\p{L} ]+")) {
                System.out.println(
                        "Ingrese un nombre válido utilizando solo letras."
                );
                continue;
            }

            return texto;
        }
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

    /**
     * Permite encender o apagar el automóvil que se encuentra en proceso.
     *
     * El comportamiento cambia según el estado actual del automóvil,
     * aplicando el patrón State.
     */
    public void cambiarEstado() {

        if (autoActual == null) {
            System.out.println(
                    "\nNo existe un automóvil en proceso para cambiar su estado."
            );
            return;
        }

        int opcion;

        do {
            System.out.println("\n=========================================");
            System.out.println("        ESTADO DEL AUTOMÓVIL");
            System.out.println("=========================================");
            System.out.println(
                    "Estado actual: " + autoActual.getEstado().getNombre()
            );
            System.out.println("1. Encender automóvil");
            System.out.println("2. Apagar automóvil");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1 -> autoActual.encender();

                case 2 -> autoActual.apagar();

                case 0 -> System.out.println(
                        "Regresando al menú principal."
                );

                default -> System.out.println(
                        "Seleccione una opción válida."
                );
            }

        } while (opcion != 0);
    }

    /**
     * Restaura la configuración anterior del automóvil en proceso.
     *
     * El historial se administra mediante Memento, permitiendo
     * recuperar un estado previo sin modificar directamente
     * los atributos internos del automóvil.
     */
    public void deshacerUltimoCambio() {

        if (autoActual == null) {
            System.out.println(
                    "\nNo existe un automóvil en proceso para deshacer cambios."
            );
            return;
        }

        CarMemento estadoAnterior = historial.deshacer();

        if (estadoAnterior == null) {
            System.out.println(
                    "\nNo existen cambios anteriores para restaurar."
            );
            return;
        }

        Car autoAntesDelCambio = autoActual;
        Car autoRestaurado = estadoAnterior.getInstantanea();

        String cambioDeshecho = identificarCambioDeshecho(
                autoAntesDelCambio,
                autoRestaurado
        );

        autoActual = autoRestaurado;

        fabrica.actualizarAutoEnProceso(
                autoAntesDelCambio,
                autoActual
        );

        System.out.println(
                "\nCambio deshecho: " + cambioDeshecho
        );

        System.out.println("\nConfiguración actual:");
        System.out.println(autoActual.obtenerDescripcion());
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

    /**
     * Compara la configuración anterior con la restaurada
     * para indicar qué cambio fue deshecho.
     *
     * @param anterior automóvil antes de restaurar el historial
     * @param restaurado automóvil recuperado mediante Memento
     * @return descripción del cambio deshecho
     */
    private String identificarCambioDeshecho(
            Car anterior,
            Car restaurado
    ) {

        if (!anterior.getColor().equals(restaurado.getColor())) {
            return "se retiró el color " + anterior.getColor();
        }

        if (anterior.getVentana() != null
                && restaurado.getVentana() == null) {
            return "se retiraron las ventanas";
        }

        if (anterior.getAcabado() != null
                && restaurado.getAcabado() == null) {
            return "se retiró el acabado";
        }

        if (!anterior.getAsientos().isEmpty()
                && restaurado.getAsientos().isEmpty()) {
            return "se retiraron los asientos";
        }

        if (anterior.getChasis() != null
                && restaurado.getChasis() == null) {
            return "se retiró el chasis";
        }

        if (anterior.getTransmision() != null
                && restaurado.getTransmision() == null) {
            return "se retiró la transmisión";
        }

        if (anterior.getMotor() != null
                && restaurado.getMotor() == null) {
            return "se retiró el motor";
        }

        if (anterior.getNombreCliente() != null
                && restaurado.getNombreCliente() == null) {
            return "se eliminó el nombre del cliente";
        }

        return "se restauró la configuración anterior";
    }

    public void demostrarProxy() {
        System.out.println("\n--- PROXY: Control de acceso y logging ---");

        // Verificar si hay un auto para usar
        Car ultimoAuto = fabrica.getUltimaConfiguracion();
        if (ultimoAuto == null) {
            System.out.println("  No hay auto disponible. Cree uno primero.");
            return;
        }

        // Crear el objeto real
        RealCar realCar = new RealCar(ultimoAuto);

        // 1. AccessProxy - usuario con permiso
        System.out.println("\n  AccessProxy - Usuario Admin:");
        AccessProxy accesoAdmin = new AccessProxy(realCar, "Admin");
        accesoAdmin.encender();
        accesoAdmin.apagar();

        // 2. AccessProxy - usuario sin permiso
        System.out.println("\n  AccessProxy - Usuario Invitado:");
        AccessProxy accesoInvitado = new AccessProxy(realCar, "Invitado");
        accesoInvitado.encender();

        // 3. LoggingProxy
        System.out.println("\n  LoggingProxy - Registro de operaciones:");
        LoggingProxy loggingProxy = new LoggingProxy(realCar);
        loggingProxy.encender();
        loggingProxy.apagar();

        // 4. VirtualProxy (lazy loading)
        System.out.println("\n  VirtualProxy - Lazy loading:");
        VirtualProxy virtualProxy = new VirtualProxy("Ana Martinez", "Azul");
        System.out.println("    Auto no creado aun");
        System.out.println("    Intentando encender (crea el auto ahora):");
        virtualProxy.encender();

        // 5. SecurityProxy (acceso + logging)
        System.out.println("\n  SecurityProxy - Acceso + Logging:");
        SecurityProxy securityProxy = new SecurityProxy(realCar, "Gerente");
        securityProxy.encender();

        SecurityProxy securityDenegado = new SecurityProxy(realCar, "Invitado");
        securityDenegado.encender();

        System.out.println();
    }
}