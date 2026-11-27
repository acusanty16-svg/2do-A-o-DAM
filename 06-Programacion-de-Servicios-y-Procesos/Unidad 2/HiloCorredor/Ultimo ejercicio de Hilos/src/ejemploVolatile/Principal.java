package ejemploVolatile;

public class Principal {
    private static volatile boolean activo = true;
    public static void main(String[] args) throws InterruptedException {
        Thread servicio = new Thread(()->{
            while (activo){
                System.out.println("Hilo funcionando");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        servicio.start();
        Thread.sleep(2000);
        System.out.println("Solicitamos detener el servicio");
        activo = false;
        servicio.join();
        System.out.println("Programa finalizado");
    }
}
