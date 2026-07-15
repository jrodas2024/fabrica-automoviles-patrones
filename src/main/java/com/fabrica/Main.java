package com.fabrica;

import com.fabrica.abstractfactory.BlackColorFactory;
import com.fabrica.abstractfactory.BlueColorFactory;
import com.fabrica.abstractfactory.ColorFactory;
import com.fabrica.abstractfactory.RedColorFactory;
import com.fabrica.builder.Car;
import com.fabrica.builder.CarBuilder;
import com.fabrica.decorator.GPSDecorator;
import com.fabrica.decorator.PremiumSoundDecorator;
import com.fabrica.decorator.SunroofDecorator;
import com.fabrica.factorymethod.ChassisFactory;
import com.fabrica.factorymethod.EngineFactory;
import com.fabrica.factorymethod.FinishFactory;
import com.fabrica.factorymethod.SeatFactory;
import com.fabrica.factorymethod.TransmissionFactory;
import com.fabrica.factorymethod.WindowFactory;
import com.fabrica.memento.Caretaker;
import com.fabrica.observer.ClientObserver;
import com.fabrica.singleton.CarFactory;

public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("  DEMOSTRACION DE PATRONES DE DISENO");
        System.out.println("  FABRICA DE AUTOS");
        System.out.println("==========================================\n");

        // =========================================================
        // SINGLETON: Fabrica unica de autos
        // =========================================================
        System.out.println("--- SINGLETON: Fabrica unica de autos ---");
        CarFactory fabrica1 = CarFactory.obtenerInstancia();
        CarFactory fabrica2 = CarFactory.obtenerInstancia();
        System.out.println("  Instancia 1: " + fabrica1.hashCode());
        System.out.println("  Instancia 2: " + fabrica2.hashCode());
        System.out.println("  Misma instancia? " + (fabrica1 == fabrica2));
        System.out.println();

        // =========================================================
        // FACTORY METHOD: Creacion de partes
        // =========================================================
        System.out.println("--- FACTORY METHOD: Creacion de partes ---");
        System.out.println("  Motores:");
        System.out.println("    " + EngineFactory.crear("gasolina"));
        System.out.println("    " + EngineFactory.crear("diesel"));
        System.out.println("    " + EngineFactory.crear("electrico"));

        System.out.println("  Transmisiones:");
        System.out.println("    " + TransmissionFactory.crear("manual"));
        System.out.println("    " + TransmissionFactory.crear("automatica"));
        System.out.println("    " + TransmissionFactory.crear("cvt"));

        System.out.println("  Chasis:");
        System.out.println("    " + ChassisFactory.crear("sedan"));
        System.out.println("    " + ChassisFactory.crear("suv"));
        System.out.println("    " + ChassisFactory.crear("deportivo"));

        System.out.println("  Asientos:");
        System.out.println("    " + SeatFactory.crear("cuero"));
        System.out.println("    " + SeatFactory.crear("tela"));
        System.out.println("    " + SeatFactory.crear("deportivo"));

        System.out.println("  Acabados:");
        System.out.println("    " + FinishFactory.crear("mate"));
        System.out.println("    " + FinishFactory.crear("brillante"));
        System.out.println("    " + FinishFactory.crear("premium"));

        System.out.println("  Ventanas:");
        System.out.println("    " + WindowFactory.crear("polarizadas"));
        System.out.println("    " + WindowFactory.crear("normales"));
        System.out.println("    " + WindowFactory.crear("uv"));
        System.out.println();

        // =========================================================
        // BUILDER + MEMENTO: Construccion con deshacer
        // =========================================================
        System.out.println("--- BUILDER + MEMENTO: Construccion con deshacer ---");
        CarBuilder constructor = new CarBuilder();
        Caretaker cuidador = new Caretaker();

        System.out.println("  Paso 1: Instalando motor...");
        constructor.conMotor(EngineFactory.crear("gasolina"));
        cuidador.guardar(constructor.guardar());

        System.out.println("  Paso 2: Instalando transmision...");
        constructor.conTransmision(TransmissionFactory.crear("automatica"));
        cuidador.guardar(constructor.guardar());

        System.out.println("  Paso 3: Instalando chasis...");
        constructor.conChasis(ChassisFactory.crear("sedan"));
        cuidador.guardar(constructor.guardar());

        System.out.println("  Pasos guardados: " + cuidador.getCantidad());

        System.out.println("  Deshaciendo paso 3 (chasis)...");
        constructor.restaurar(cuidador.deshacer());
        System.out.println("  Pasos restantes: " + cuidador.getCantidad());

        System.out.println("  Re-instalando chasis SUV...");
        constructor.conChasis(ChassisFactory.crear("suv"));
        cuidador.guardar(constructor.guardar());

        System.out.println("  Instalando asientos...");
        constructor.conAsientos(SeatFactory.crear("cuero"), 5);

        System.out.println("  Aplicando acabado...");
        constructor.conAcabado(FinishFactory.crear("premium"));

        System.out.println("  Instalando ventanas...");
        constructor.conVentana(WindowFactory.crear("polarizadas"));
        System.out.println();

        // =========================================================
        // ABSTRACT FACTORY: Aplicar colores
        // =========================================================
        System.out.println("--- ABSTRACT FACTORY: Aplicar colores ---");
        Car carroBase = constructor.obtenerCar();
        ColorFactory[] fabricasColor = {
            new RedColorFactory(),
            new BlueColorFactory(),
            new BlackColorFactory()
        };

        for (ColorFactory cf : fabricasColor) {
            Car carroColoreado = carroBase.clonar();
            cf.aplicarColor(carroColoreado);
            System.out.println("    Auto pintado de " + cf.getNombreColor());
        }
        System.out.println();

        RedColorFactory fabricaRojo = new RedColorFactory();
        fabricaRojo.aplicarColor(carroBase);

        // =========================================================
        // OBSERVER + SINGLETON: Producir auto y notificar
        // =========================================================
        System.out.println("--- OBSERVER: Registro de clientes y fabricacion ---");
        ClientObserver juan = new ClientObserver("Juan Perez");
        ClientObserver maria = new ClientObserver("Maria Lopez");
        ClientObserver carlos = new ClientObserver("Carlos Ruiz");

        fabrica1.getNotificador().registrarObservador(juan);
        fabrica1.getNotificador().registrarObservador(maria);
        fabrica1.getNotificador().registrarObservador(carlos);

        Car auto1 = fabrica1.producirCar("Juan Perez", constructor);
        System.out.println();

        // =========================================================
        // PROTOTYPE: Clonar ultima configuracion
        // =========================================================
        System.out.println("--- PROTOTYPE: Clonacion de configuracion ---");
        Car clon = fabrica1.getUltimaConfiguracion();
        System.out.println("  Auto original (cliente: " + auto1.getNombreCliente() + "):");
        System.out.println("    Color: " + auto1.getColor());
        System.out.println("    Motor: " + auto1.getMotor());
        System.out.println("    Transmision: " + auto1.getTransmision());

        System.out.println("  Auto clonado (cliente: " + clon.getNombreCliente() + "):");
        System.out.println("    Color: " + clon.getColor());
        System.out.println("    Motor: " + clon.getMotor());
        System.out.println("    Transmision: " + clon.getTransmision());

        clon.setNombreCliente("Maria Lopez");
        clon.setColor("Azul");
        System.out.println("  Clon modificado para Maria Lopez (color Azul)");
        System.out.println("  Original sigue siendo: " + auto1.getNombreCliente() + " - " + auto1.getColor());
        System.out.println("  Clon ahora es: " + clon.getNombreCliente() + " - " + clon.getColor());
        System.out.println();

        // =========================================================
        // STATE: Encendido / Apagado
        // =========================================================
        System.out.println("--- STATE: Estados del automovil ---");
        System.out.println("  Estado inicial: " + auto1.getEstado().getNombre());
        auto1.encender();
        System.out.println("  Estado actual: " + auto1.getEstado().getNombre());
        auto1.encender();
        auto1.apagar();
        System.out.println("  Estado final: " + auto1.getEstado().getNombre());
        auto1.apagar();
        System.out.println();

        // =========================================================
        // DECORATOR: Agregar accesorios
        // =========================================================
        System.out.println("--- DECORATOR: Accesorios del automovil ---");
        Car vehiculoBase = carroBase.clonar();

        Car conTechoSolar = new SunroofDecorator(vehiculoBase);
        System.out.println("  Auto con techo solar:");
        System.out.println(conTechoSolar.obtenerDescripcion());

        Car conTechoYGPS = new GPSDecorator(conTechoSolar);
        System.out.println("\n  Auto con techo solar + GPS:");
        System.out.println(conTechoYGPS.obtenerDescripcion());

        Car completo = new PremiumSoundDecorator(conTechoYGPS);
        System.out.println("\n  Auto con todos los accesorios:");
        System.out.println(completo.obtenerDescripcion());
        System.out.println();

        // =========================================================
        // Fabricar mas autos y listar
        // =========================================================
        System.out.println("--- Fabricando autos adicionales ---");
        CarBuilder constructor2 = new CarBuilder();
        constructor2.conMotor(EngineFactory.crear("diesel"))
                    .conTransmision(TransmissionFactory.crear("manual"))
                    .conChasis(ChassisFactory.crear("deportivo"))
                    .conAsientos(SeatFactory.crear("deportivo"), 2)
                    .conAcabado(FinishFactory.crear("mate"))
                    .conVentana(WindowFactory.crear("normales"));
        new BlackColorFactory().aplicarColor(constructor2.obtenerCar());
        fabrica1.producirCar("Carlos Ruiz", constructor2);

        fabrica1.listarAutosProducidos();
        System.out.println();

        // =========================================================
        // RESUMEN FINAL
        // =========================================================
        System.out.println("==========================================");
        System.out.println("  PATRONES IMPLEMENTADOS:");
        System.out.println("  1. Singleton - Fabrica unica");
        System.out.println("  2. Factory Method - Creacion de partes");
        System.out.println("  3. Abstract Factory - Colores de autos");
        System.out.println("  4. Builder - Construccion paso a paso");
        System.out.println("  5. Prototype - Clonacion de autos");
        System.out.println("  6. Memento - Deshacer pasos");
        System.out.println("  7. State - Estados encendido/apagado");
        System.out.println("  8. Observer - Notificacion a clientes");
        System.out.println("  9. Decorator - Accesorios opcionales");
        System.out.println("==========================================");
        System.out.println();
        System.out.println("==========================================");
        System.out.println("  PRINCIPIOS SOLID APLICADOS:");
        System.out.println("  S - Single Responsibility:");
        System.out.println("      Car solo modela datos del vehiculo");
        System.out.println("      CarBuilder solo construye");
        System.out.println("      CarNotifier solo notifica");
        System.out.println("      CarFactory solo produce autos");
        System.out.println("  O - Open/Closed:");
        System.out.println("      EngineFactory usa registro extensible");
        System.out.println("      Nuevos tipos sin modificar codigo");
        System.out.println("  L - Liskov Substitution:");
        System.out.println("      Todas las subclases de Part y State");
        System.out.println("      son intercambiables correctamente");
        System.out.println("  I - Interface Segregation:");
        System.out.println("      Interfaces especificas: Part, State,");
        System.out.println("      Observer, Prototype, ColorFactory");
        System.out.println("  D - Dependency Inversion:");
        System.out.println("      Clases de alto nivel dependen de");
        System.out.println("      abstracciones (Part, State,");
        System.out.println("      Observer), no de implementaciones");
        System.out.println("==========================================");
    }
}
