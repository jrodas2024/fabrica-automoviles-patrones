package com.fabrica;

import com.fabrica.controller.FabricaController;
import com.fabrica.view.MenuPrincipal;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        MenuPrincipal menu = new MenuPrincipal();
        FabricaController controller = new FabricaController(scanner);

        int opcion;

        do {
            menu.mostrar();
            opcion = leerEntero(scanner);

            switch (opcion) {
                case 1 -> controller.crearAutomovil();
                case 2 -> controller.duplicarUltimaConfiguracion();
                case 3 -> controller.agregarAccesorios();
                case 4 -> controller.cambiarEstado();
                case 5 -> controller.deshacerUltimoCambio();
                case 6 -> controller.verAutomoviles();
                case 7 -> controller.finalizarYNotificar();
                case 8 -> controller.demostrarProxy();
                case 0 -> System.out.println("\nSaliendo del sistema...");
                default -> System.out.println("\nOpción no válida.");
            }

        } while (opcion != 0);

        scanner.close();
    }

    private static int leerEntero(Scanner scanner) {

        while (!scanner.hasNextInt()) {
            System.out.println("Ingrese un número válido:");
            scanner.nextLine();
        }

        int numero = scanner.nextInt();
        scanner.nextLine();

        return numero;
    }
}