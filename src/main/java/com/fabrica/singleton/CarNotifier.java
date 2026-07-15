package com.fabrica.singleton;
import com.fabrica.observer.Observer;
import java.util.ArrayList;
import java.util.List;

/**
 * Administra los observadores registrados en la fábrica.
 *
 * Cuando un automóvil termina su fabricación, se busca al cliente
 * correspondiente y se le envía la notificación.
 *
 * Patrón aplicado: Observer.
 */
public class CarNotifier {

    private final List<Observer> observadores;

    public CarNotifier() {
        this.observadores = new ArrayList<>();
    }

    /**
     * Registra un observador si todavía no existe otro con el mismo nombre.
     *
     * @param observador Cliente que recibirá notificaciones.
     */
    public void registrarObservador(Observer observador) {

        for (Observer registrado : observadores) {
            if (registrado.getNombre()
                    .equalsIgnoreCase(observador.getNombre())) {

                System.out.println(
                        "El cliente ya se encuentra registrado como observador."
                );
                return;
            }
        }

        observadores.add(observador);

        System.out.println(
                "Cliente " + observador.getNombre()
                        + " registrado para recibir notificaciones."
        );
    }

    /**
     * Elimina un observador de la lista.
     *
     * @param observador Cliente que dejará de recibir notificaciones.
     */
    public void eliminarObservador(Observer observador) {
        observadores.remove(observador);
    }

    /**
     * Envía una notificación únicamente al cliente indicado.
     *
     * @param nombreCliente Nombre del cliente propietario del automóvil.
     * @param mensaje Mensaje relacionado con la fabricación.
     */
    public void notificarCliente(
            String nombreCliente,
            String mensaje
    ) {

        for (Observer observador : observadores) {

            if (observador.getNombre()
                    .equalsIgnoreCase(nombreCliente)) {

                observador.actualizar(mensaje);
                return;
            }
        }

        System.out.println(
                "No se encontró un observador registrado para "
                        + nombreCliente + "."
        );
    }

    /**
     * Devuelve una copia de los observadores registrados.
     *
     * @return Lista de observadores.
     */
    public List<Observer> getObservadores() {
        return new ArrayList<>(observadores);
    }
}