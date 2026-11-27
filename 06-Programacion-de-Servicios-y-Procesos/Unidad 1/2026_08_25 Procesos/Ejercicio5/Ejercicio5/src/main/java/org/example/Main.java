package org.example;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Process> procesos = new ArrayList<>();
        int totalOK = 0;
        int totalError = 0;
        for(String comando: args){
            ProcessBuilder pb = new ProcessBuilder(comando);
            try{
                Process proceso = pb.start();
                procesos.add(proceso);
            }catch (IOException e ){
                System.out.println("[ERROR] al crear procesos");
            }
        }
        for(Process p: procesos){
            try{
                int codigo = p.waitFor();
                if (codigo == 0){
                    totalOK++;
                }else {
                    totalError++;
                }
            }catch (InterruptedException e ){
                System.out.println("[ERROR] al crear procesos");
            }
        }
        System.out.println("Procesos terminados correctamente: "+totalOK);
        System.out.println("Procesos terminados incorrectamente: "+totalError);
    }
}