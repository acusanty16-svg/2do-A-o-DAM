package ejemploColaPreparada;

public class Cliente extends Thread{
    private final Almacen almacen;
    public Cliente(Almacen almacen, String nombre){
        super(nombre);
        this.almacen = almacen;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            Paquete p = null;
            try {
                p = almacen.recogerPaquete();
                System.out.println("Paquete recogido "+p);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
