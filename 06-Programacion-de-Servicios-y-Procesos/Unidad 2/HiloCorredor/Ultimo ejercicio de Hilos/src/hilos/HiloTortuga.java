package hilos;

import java.util.concurrent.ThreadLocalRandom;

public class HiloTortuga extends Thread{

    private int casillaActual;
    private int casillaFin;


    public HiloTortuga(String nombre, int casillaFin) {
        super(nombre);
        this.casillaFin = casillaFin;
        this.casillaActual = 1;
    }

    @Override
    public void run() {
        do {
            int aleatorio = ThreadLocalRandom.current().nextInt(0, 100);
            if (aleatorio < 50) {
                System.out.println(this.getName() + "Avanza tres casillas");
                this.casillaActual += 3;
            } else if (aleatorio < 70) {
                System.out.println(this.getName() + "Retrocede 6 casillas");
                this.casillaActual -= 6;
                if (this.casillaActual < 1) {
                    this.casillaActual = 1;
                }
            } else {
                System.out.println(this.getName() + "Avanza 1 casilla");
                this.casillaActual += 1;
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }while(casillaActual < casillaFin);
        System.out.println(this.getName() + " Ha terminado!!");
    }
}
