package org.example;

import org.example.controlador.GeneralController;

public class Main {
    public static void main(String[] args) {
        GeneralController controlador = new GeneralController();

        controlador.mostrarPoblacionTotal();
        controlador.mostrarComunidadesExtremas();
        controlador.mostrarProvincia();
        controlador.mostrarPorcentajeMujeres();
    }
}
