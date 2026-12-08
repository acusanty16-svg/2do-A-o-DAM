package ejemploDiagnostico;

public class Ejemplo1 {
    public static void main(String[] args) throws InterruptedException {


        Runnable tarea = () -> {
            String nombre = Thread.currentThread().getName();
            System.out.println("Inicio de "+nombre);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Fin de: "+nombre);
        };
        Thread hilo1 = new Thread(tarea, "Hilo-Pedro-Juan");
        Thread hilo2 = new Thread(tarea, "Hilo-Mari-Carmen");
        hilo1.start();
        hilo2.start();

        System.out.println(hilo1.getState());

        hilo1.join();
        hilo2.join();
        System.out.println("Hilos Terminados...");
        System.out.println(hilo1.getState());
    }
}
