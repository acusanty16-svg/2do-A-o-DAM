public class Principal {

    public static void main(String[] args) {
        HiloCorredor c1 = new HiloCorredor("Pepe");
        HiloCorredor c2 = new HiloCorredor("Ana");
        //c1.start() depende de como lo quieras inicializar

        try {
            c1.join();
            c2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Carrera finalizada");
        System.out.println("Tiempo corredor 1: " + c1.getTiempoTotal());
        System.out.println("Tiempo corredor 2: " + c2.getTiempoTotal());
    }
}
