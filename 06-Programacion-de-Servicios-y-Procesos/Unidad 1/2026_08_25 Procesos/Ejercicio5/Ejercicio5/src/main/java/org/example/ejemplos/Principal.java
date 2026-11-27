package org.example.ejemplos;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        System.out.println("Tabla del "+n);
        for (int a = 1; a <=10 ; a++) {
            System.out.println(n*a);
        }
        scanner.close();
    }
}
