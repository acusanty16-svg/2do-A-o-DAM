package hilos;

import java.util.concurrent.ThreadLocalRandom;

public class HiloLiebre implements Runnable{
    private int casillaActual;
    private int casillaFin;
    private Thread hilo;

    public HiloLiebre(String nombre, int casillaFin) {
        //super(nombre);
        this.hilo = new Thread(this, nombre);
        this.casillaFin = casillaFin;
        this.casillaActual = 1;
        hilo.start();
    }
    @Override
    public void run() {
        do {
            int aleatorio = ThreadLocalRandom.current().nextInt(0, 100);
            if (aleatorio < 40) {
                System.out.println(hilo.getName() + "No hace nada");
                this.casillaActual += 3;
            } else if (aleatorio < 60) {
                System.out.println(hilo.getName() + "Avanza 9 casillas");
                this.casillaActual += 9;
//                this.casillaActual += 6;
//                if (this.casillaActual < 1) {
//                    this.casillaActual = 1;
//                }
            } else if(aleatorio < 80){
                System.out.println(hilo.getName() + "Retrocede 9 casilla");
                this.casillaActual -= 8;
                if (this.casillaActual < 1) {
                    this.casillaActual = 1;
                }
            }else{
                System.out.println(hilo.getName() + "Avanza 3 casillas ");
                this.casillaActual +=3;
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }while(casillaActual < casillaFin);
        System.out.println(hilo.getName() + " Ha terminado!!");
    }

    public Thread getHilo() {
        return hilo;
    }
}
