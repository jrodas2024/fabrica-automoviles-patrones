package com.fabrica.singleton;

import com.fabrica.builder.Car;
import com.fabrica.builder.CarBuilder;

import java.util.ArrayList;
import java.util.List;

/**
 * Administra el proceso general de fabricación de automóviles.
 *
 * La clase aplica Singleton para garantizar que exista una sola
 * fábrica durante toda la ejecución del sistema.
 */
public class CarFactory {

    private static CarFactory instancia;

    private final CarNotifier notificador;
    private final List<Car> autosProducidos;
    private final List<Car> autosEnProceso;

    private Car ultimaConfiguracion;

    /**
     * El constructor es privado para impedir que se creen
     * fábricas adicionales desde otras clases.
     */
    private CarFactory() {
        this.notificador = new CarNotifier();
        this.autosProducidos = new ArrayList<>();
        this.autosEnProceso = new ArrayList<>();
    }

    /**
     * Devuelve la única instancia disponible de la fábrica.
     *
     * @return Instancia única de CarFactory.
     */
    public static CarFactory obtenerInstancia() {

        if (instancia == null) {
            instancia = new CarFactory();
        }

        return instancia;
    }

    public CarNotifier getNotificador() {
        return notificador;
    }

    /**
     * Registra un automóvil que acaba de iniciar su fabricación.
     *
     * @param nombreCliente Nombre del cliente propietario.
     * @param constructor Builder que contiene la configuración.
     * @return Automóvil registrado en proceso.
     */
    public Car registrarAutoEnProceso(
            String nombreCliente,
            CarBuilder constructor
    ) {

        System.out.println(
                "\n--- Iniciando fabricación para "
                        + nombreCliente + " ---"
        );

        constructor.conNombreCliente(nombreCliente);

        Car car = constructor.construir();

        autosEnProceso.add(car);

        System.out.println(
                "El automóvil fue registrado en proceso."
        );

        return car;
    }

    /**
     * Finaliza la fabricación de un automóvil.
     *
     * El automóvil pasa de la lista de procesos a la lista de
     * autos terminados. También se almacena como última configuración
     * y se notifica únicamente al cliente correspondiente.
     *
     * @param car Automóvil que se desea finalizar.
     * @return true si la operación se realizó correctamente.
     */
    public boolean finalizarFabricacion(Car car) {

        if (car == null || !autosEnProceso.contains(car)) {
            System.out.println(
                    "No existe un automóvil en proceso para finalizar."
            );
            return false;
        }

        if (!estaCompleto(car)) {
            System.out.println(
                    "El automóvil no puede finalizarse porque está incompleto."
            );
            return false;
        }

        autosEnProceso.remove(car);
        autosProducidos.add(car);

        ultimaConfiguracion = car.clonar();

        String mensaje =
                "Su automóvil ha terminado el proceso de fabricación.";

        System.out.println(
                "Automóvil completado para "
                        + car.getNombreCliente() + "."
        );

        notificador.notificarCliente(
                car.getNombreCliente(),
                mensaje
        );

        return true;
    }

    /**
     * Devuelve una copia de la última configuración terminada.
     *
     * @return Automóvil clonado o null si todavía no existen autos.
     */
    public Car getUltimaConfiguracion() {

        if (ultimaConfiguracion == null) {
            return null;
        }

        return ultimaConfiguracion.clonar();
    }

    /**
     * Muestra la configuración completa de los automóviles terminados.
     */
    public void listarAutosProducidos() {

        System.out.println(
                "\n--- Automóviles producidos ("
                        + autosProducidos.size() + ") ---"
        );

        if (autosProducidos.isEmpty()) {
            System.out.println(
                    "Todavía no existen automóviles terminados."
            );
            return;
        }

        for (int i = 0; i < autosProducidos.size(); i++) {

            Car car = autosProducidos.get(i);

            System.out.println(
                    "\nAutomóvil " + (i + 1)
            );

            System.out.println(
                    "-----------------------------------------"
            );

            System.out.println(car.obtenerDescripcion());
        }
    }

    /**
     * Sustituye un automóvil en proceso por su versión actualizada.
     *
     * Este método se utiliza cuando el automóvil recibe accesorios
     * mediante el patrón Decorator.
     *
     * @param autoAnterior automóvil registrado inicialmente
     * @param autoActualizado automóvil con los accesorios agregados
     * @return true si se encontró y actualizó el automóvil
     */
    public boolean actualizarAutoEnProceso(
            Car autoAnterior,
            Car autoActualizado
    ) {
        int posicion = autosEnProceso.indexOf(autoAnterior);

        if (posicion == -1) {
            return false;
        }

        autosEnProceso.set(posicion, autoActualizado);
        return true;
    }

    /**
     * Registra directamente un automóvil ya configurado.
     *
     * Este método se utiliza al duplicar una configuración mediante
     * Prototype, conservando las piezas y los accesorios del automóvil.
     *
     * @param car automóvil que será registrado en proceso
     * @return automóvil registrado
     */
    public Car registrarAutoEnProceso(Car car) {

        if (car == null) {
            throw new IllegalArgumentException(
                    "El automóvil no puede ser nulo."
            );
        }

        System.out.println(
                "\n--- Iniciando fabricación para "
                        + car.getNombreCliente() + " ---"
        );

        autosEnProceso.add(car);

        System.out.println(
                "El automóvil fue registrado en proceso."
        );

        return car;
    }

    /**
     * Verifica que el automóvil tenga instalados
     * todos sus componentes principales.
     *
     * @param car Automóvil que será validado.
     * @return true si el automóvil está completo.
     */
    private boolean estaCompleto(Car car) {

        return car.getMotor() != null
                && car.getTransmision() != null
                && car.getChasis() != null
                && !car.getAsientos().isEmpty()
                && car.getAcabado() != null
                && car.getVentana() != null
                && car.getColor() != null
                && !car.getColor().equalsIgnoreCase("Sin pintar");
    }

    /**
     * Devuelve una copia de la lista de automóviles terminados.
     */
    public List<Car> getAutosProducidos() {
        return new ArrayList<>(autosProducidos);
    }

    /**
     * Devuelve una copia de la lista de automóviles en proceso.
     */
    public List<Car> getAutosEnProceso() {
        return new ArrayList<>(autosEnProceso);
    }
}