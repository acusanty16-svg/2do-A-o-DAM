package ejemploProductorConsumidor;

import java.util.LinkedList;
import java.util.List;

public class Almacen {
    private List<Paquete> paquetes;
    private final static int CAPACIDAD = 5;

    public Almacen(){
        this.paquetes = new LinkedList<Paquete>();
    }

    public synchronized void dejarPaquete(Paquete paquete){
        while(paquetes.size() == CAPACIDAD){
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        paquetes.add(paquete);
        System.out.println("Transportista deja paquete "+paquete);
        notifyAll();
    }

    public synchronized Paquete recogerPaquete() {
        while (paquetes.isEmpty()){
            System.out.println("Cliente a la espera...");
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        Paquete p = paquetes.remove(0);
        notifyAll();
        return p;
    }
}
