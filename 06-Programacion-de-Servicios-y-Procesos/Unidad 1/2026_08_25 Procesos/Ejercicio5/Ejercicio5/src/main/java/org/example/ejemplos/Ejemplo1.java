package org.example.ejemplos;

import java.io.*;

public class Ejemplo1{
    public static void main(String[] args) {
        ProcessBuilder pb = new ProcessBuilder("cmd","/C","dir", "c:\\");
        //ProcessBuilder pb = new ProcessBuilder("cmd","/C","dor", "c:\\");
        //pb.directory(new File("C:\\"));

        try {
            Process p = pb.start();
            InputStream is = p.getInputStream();
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            String linea;
            while((linea = br.readLine())!=null){
                System.out.println(linea);
            }

            InputStream ise = p.getErrorStream();
            BufferedReader bre = new BufferedReader(new InputStreamReader(ise));
            while((linea = bre.readLine())!=null){
                System.out.println(linea);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

