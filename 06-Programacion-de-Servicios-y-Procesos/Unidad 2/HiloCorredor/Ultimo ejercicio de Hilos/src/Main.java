import hilos.HiloLiebre;
import hilos.HiloTortuga;

public class Main {
    public static void main(String[] args)  {
        int casillaFin = 20;
        HiloTortuga t = new HiloTortuga("Tortuga", casillaFin);
        t.start();

        HiloLiebre l = new HiloLiebre("Liebre", casillaFin);
        try {
            t.join();
            l.getHilo().join();
        } catch (InterruptedException e) {
            System.out.println("[ERROR] Hilo interrumpido");;
        }

        System.out.println("Fin de la carrera");
    }
}