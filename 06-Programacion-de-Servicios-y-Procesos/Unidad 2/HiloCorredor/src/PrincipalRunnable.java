public class PrincipalRunnable {
    public static void main(String[] args) {
        HiloCorredorRunnable c1 = new HiloCorredorRunnable("Pepe");
        HiloCorredorRunnable c2 = new HiloCorredorRunnable("Ana");

        try {
            //c1.join();
            //c2.join();7
            c1.getHilo().join();
            c2.getHilo().join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Carrera finalizada");
        System.out.println("Tiempo corredor 1: " + c1.getTiempoTotal());
        System.out.println("Tiempo corredor 2: " + c2.getTiempoTotal());
    }
}
