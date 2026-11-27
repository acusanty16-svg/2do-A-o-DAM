package org.example.ejemplos;

import java.io.File;
import java.io.IOException;

public class Lanzador {
    public static void main(String[] args) {
        ProcessBuilder pb = new ProcessBuilder("java","org.example.ejemplos.Principal");
        pb.directory(new File("bin"));
        pb.redirectInput(new File("entrada.txt"));
        pb.redirectError(new File("error.txt"));
        pb.redirectOutput(new File("salida.txt"));

        ProcessBuilder pb1 = new ProcessBuilder("java","org.example.ejemplos.Principal");
        pb1.directory(new File("bin"));
        pb1.redirectInput(new File("entrada1.txt"));
        pb1.redirectError(new File("error1.txt"));
        pb1.redirectOutput(new File("salida1.txt"));

        try {
            Process p = pb.start();
            Process p1 = pb1.start();

            p.waitFor();
            p1.waitFor();
        } catch (IOException e) {
            System.out.println("[ERROR] al ejecutar el proceso");
        } catch (InterruptedException e) {
            System.out.println("[ERROR] Proceso interrumpido");
        }
    }
}
