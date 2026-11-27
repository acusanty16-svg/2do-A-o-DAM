package ejemploProductorConsumidor;

public class Principal {
    public static void main(String[] args) throws InterruptedException {
        Almacen almacen = new Almacen();
        Transportista transportista = new Transportista(almacen, "Seur");
        Cliente cliente = new Cliente(almacen, "Ana");

        transportista.start();
        cliente.start();

        transportista.join();
        cliente.join();

        System.out.println("== Programa finalizado ==");
    }
}
