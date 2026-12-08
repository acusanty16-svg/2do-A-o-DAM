package ejemploColaPreparada;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Almacen {
    private BlockingQueue<Paquete> paquetes;
    private final static int CAPACIDAD = 5;

    public Almacen(){
        this.paquetes = new ArrayBlockingQueue<>(CAPACIDAD);
    }

    public void dejarPaquete(Paquete paquete) throws InterruptedException {
        paquetes.put(paquete);
        System.out.println("Transportista deja paquete "+paquete);
    }

    public Paquete recogerPaquete() throws InterruptedException {
        Paquete p = paquetes.take();
        return p;
    }
}
