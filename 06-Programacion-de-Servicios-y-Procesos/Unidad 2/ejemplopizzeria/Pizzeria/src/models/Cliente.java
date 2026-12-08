package models;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nombre;
    private String direccion;
    private List<Pizza> pizzas;

    public Cliente(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.pizzas = new ArrayList<>();
    }

    public void entregarPizza(Pizza pizza) {
        pizzas.add(pizza);
        System.out.println("La pizza: "+pizza.getNombre()+" ha sido entregada a: "+nombre);
    }
    public void mostrarPizzasComprada(){
        System.out.println("Las pizzas compradas por "+nombre+" son: ");
        for (Pizza pizza : pizzas) {
            System.out.println(pizza.getNombre());
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "El cliente: " + nombre + "\n" +
                "Con la direccion: " + direccion +" ha comprado"
                + pizzas.size() + " pizzas";
    }
}
