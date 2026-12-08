package ejemploDeadLock;

public class Principal {
    public static void main(String[] args) throws InterruptedException {
        Object recursoA = new Object();
        Object recursoB = new Object();

        Thread hilo1 = new Thread(()->{
            synchronized (recursoA) {
                System.out.println("Tiene el recursoA");

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Intentamos obtener el recurso B");
                synchronized (recursoB) {
                    System.out.println("Tiene el recursoB");
                }
            }
        });
        Thread hilo2 = new Thread(()->{
            synchronized (recursoA) {
                System.out.println("Tiene el recursoA");

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Intentamos obtener el recurso B");
                synchronized (recursoB) {
                    System.out.println("Tiene el recursoB");
                }
            }
        });
        hilo1.start();
        hilo2.start();

        hilo1.join();
        hilo2.join();
    }
}
