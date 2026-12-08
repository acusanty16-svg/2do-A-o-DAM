public class HiloCocinero implements Runnable{

    private Restaurante restaurante;
    private Thread hilo;

    public HiloCocinero(String nombre, Restaurante restaurante){
        this.hilo = new Thread(this,nombre);
        this.restaurante = restaurante;
        this.hilo.start();
    }
    @Override
    public void run() {
        try {
        //Bucle infinito hasta que cierre el restaurante
        while(true){
            if (!restaurante.isAbierto()){
                System.out.println("[INFO] Cerrado restaurante, fin del turno de "+hilo.getName());
                break;
            }
            //Recoger Pedido
            Pedido pedido = restaurante.obtenerPedidos();
            System.out.println("[INFO] Cocinero "+hilo.getName()+" recoge pedido "+pedido);

            //Preparar Pedido
            Thread.sleep(1000);


            //Marcar el pedido como completado
            restaurante.completarPedido(pedido);
            }
        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
