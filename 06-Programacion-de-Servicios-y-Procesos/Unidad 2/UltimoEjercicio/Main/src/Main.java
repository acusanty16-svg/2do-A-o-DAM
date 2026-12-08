public class Main {
    public static void main(String[] args) {

    Restaurante restaurante = new Restaurante();

    HiloCocinero cocinero = new HiloCocinero("José Maria",restaurante);
    HiloCocinero cocinero2 = new HiloCocinero("Carlos",restaurante);
    HiloCliente cliente = new HiloCliente("Pedro Juan",restaurante);
    HiloCliente cliente2 = new HiloCliente("Mari Carmen",restaurante);
    cliente.start();
    cliente2.start();
    }
}