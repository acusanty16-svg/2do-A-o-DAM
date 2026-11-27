import java.io.IOException;

public class EjecutorPotencia {
    public static void main(String[] args) {
        ProcessBuilder pb1 = new ProcessBuilder("java", "Main","4","2");
        ProcessBuilder pb2 = new ProcessBuilder("java", "Main","4","hola");

        try {
            pb1.start();
            pb2.start();
        } catch (IOException e) {
            System.out.println("[ERROR] En la ejecucion del primer proceso");
            e.printStackTrace();
        }
    }
}
