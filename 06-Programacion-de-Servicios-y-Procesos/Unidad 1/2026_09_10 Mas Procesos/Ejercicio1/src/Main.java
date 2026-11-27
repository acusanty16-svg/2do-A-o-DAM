import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) {
    ProcessBuilder pb = new ProcessBuilder("cmd", "/C","dirrrr");
        try {
            Process p = pb.start();
            InputStream is = p.getErrorStream();
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            String linea;
            while((linea = br.readLine())!= null){
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Al ejecutar el proceso");
        }
    }
}