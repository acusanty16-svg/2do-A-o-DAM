import java.io.*;

public class Main {
    public static void main(String[] args) {
        if(args.length != 1){
            System.out.println("[ERROR] El programa necesita un solo argumento");
            System.exit(1);
        }

        String ruta = args[0];
        File fichero = new File(ruta);

        if(fichero.isDirectory()){
            ProcessBuilder pb = new ProcessBuilder("cmd","/C","dir", ruta);
            try {
                Process p = pb.start();
                InputStream is = p.getInputStream();
                BufferedReader br = new BufferedReader(new InputStreamReader(is));
                String linea;
                int contador = 1;
                while((linea = br.readLine())!= null){
                    System.out.println(contador+ ": "+linea);
                    contador++;
                }
            } catch (IOException e) {
                System.out.println("[ERROR] Al ejecutar el proceso");
            }

        }else {
            System.out.println("[ERROR] la ruta "+ruta+" no es un directorio");
            System.exit(1);
        }

    }
}