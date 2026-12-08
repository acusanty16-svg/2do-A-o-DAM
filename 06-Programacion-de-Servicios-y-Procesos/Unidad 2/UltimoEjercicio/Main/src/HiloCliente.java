public class HiloCliente extends Thread{
    private Restaurante restaurante;

    public HiloCliente(String nombre, Restaurante restaurante){
        super(nombre);
        this.restaurante = restaurante;
    }

    @Override
    public void run() {
        Pedido pedido = new Pedido(1, "Pasta", 12.5);
        System.out.println("[INFO] Cliente: "+getName()+" ha realizado el pedido: "+pedido);
        restaurante.recibirPedido(pedido);
    }
}
