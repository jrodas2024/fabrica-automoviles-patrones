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
     * Muestra un resumen de los automóviles producidos.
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
                    (i + 1) + ". Cliente: "
                            + car.getNombreCliente()
                            + " | Color: "
                            + car.getColor()
            );
        }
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