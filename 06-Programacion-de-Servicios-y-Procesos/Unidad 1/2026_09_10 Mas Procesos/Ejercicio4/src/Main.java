import java.io.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Generar aleatorio (N para finalizar)");
        String opcion = scanner.nextLine();

        while(!opcion.equalsIgnoreCase("N")){
            ProcessBuilder pb = new ProcessBuilder("java","Aleatorios");
            //pb.directory(new File("out/production/Ejercicio4")); Esto se deja asi para que lo pueda usar desde la consola
            try{

                Process p = pb.start();

                InputStream is = p.getInputStream();
                BufferedReader br = new BufferedReader(new InputStreamReader(is));
                String linea;
                System.out.println("=== Llamada ==");
                while((linea = br.readLine())!= null){
                    System.out.println(linea);
                }
            } catch (IOException e) {
                System.out.println("[ERROR] al lanzar el proceso");
                e.printStackTrace();
            }
            System.out.println("Generar aleatorio (N para finalizar)");
            opcion = scanner.nextLine();
        }
        scanner.close();
    }
}
