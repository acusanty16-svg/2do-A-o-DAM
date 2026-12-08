import models.Cliente;
import models.Cuenta;
import models.Mostrador;
import models.Pizzero;
import models.Repartidor;

import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // 1. Clientes y carta de sabores
        List<Cliente> clientes = List.of(
                new Cliente("Ana", "C/ Diagonal 120"),
                new Cliente("Luis", "C/ Balmes 45"),
                new Cliente("Marta", "Av. Meridiana 88"),
                new Cliente("David", "C/ Aragón 210")
        );

        List<String> sabores = List.of(
                "Margarita",
                "Pepperoni",
                "Cuatro Quesos",
                "Barbacoa",
                "Carbonara"
        );

        // 2. Recursos compartidos (monitores)
        Mostrador mostrador = new Mostrador(5);
        Cuenta cuenta = new Cuenta();

        // 3. Hilos (Productor y Consumidor)
        Pizzero pizzero = new Pizzero(mostrador, cuenta, clientes, sabores, "Pizzero-Luigi");
        Repartidor repartidor = new Repartidor(mostrador, cuenta, "Repartidor-Carlos");

        System.out.println("========== ABRIENDO LA PIZZERÍA ==========\n");
        pizzero.start();
        repartidor.start();

        // 4. Mediciones a los 5 s, 10 s y 20 s (pausas: 5 s -> +5 s -> +10 s)
        Thread.sleep(5000);
        System.out.println("\n---------- CORTE: 5 SEGUNDOS ----------");
        cuenta.mostrarInfo();
        System.out.println("---------------------------------------\n");

        Thread.sleep(5000);
        System.out.println("\n---------- CORTE: 10 SEGUNDOS ---------");
        cuenta.mostrarInfo();
        System.out.println("---------------------------------------\n");

        Thread.sleep(10000);
        System.out.println("\n---------- CORTE: 20 SEGUNDOS (CIERRE DE COCINA) ----------");
        cuenta.mostrarInfo();
        mostrador.cerrarCocina();
        System.out.println("-----------------------------------------------------------\n");

        // 5. Esperar a que termine el pizzero y el repartidor entregue las pizzas pendientes
        pizzero.join();
        repartidor.join();

        // 6. Balance final
        System.out.println("\n========== BALANCE FINAL DEL TURNO ==========");
        cuenta.mostrarInfo();
        boolean todoCuadra = cuenta.getPizzasCocinadas() == cuenta.getPizzasEntregadas();
        System.out.println("¿Cocinadas == Entregadas? -> " + (todoCuadra ? "SÍ (sin pérdida de pizzas)" : "NO"));

        System.out.println("\n========== RESUMEN POR CLIENTE ==========");
        for (Cliente cliente : clientes) {
            cliente.mostrarPizzasComprada();
        }
    }
}
