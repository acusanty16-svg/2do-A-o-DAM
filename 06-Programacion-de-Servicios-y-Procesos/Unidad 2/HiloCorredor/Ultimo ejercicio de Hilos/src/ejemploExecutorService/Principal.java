package ejemploExecutorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Principal {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        Runnable tarea = () -> {
            String nombre = Thread.currentThread().getName();
            System.out.println("Inicio Tarea: "+nombre);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Fin Tarea: "+nombre);
        };
        for (int i = 1 ; i <5; i++) {
            executor.submit(tarea);
        }
        executor.shutdown();
    }
}
