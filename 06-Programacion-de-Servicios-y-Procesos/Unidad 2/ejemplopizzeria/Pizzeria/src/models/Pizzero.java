package models;

import java.util.List;
import java.util.Random;

public class Pizzero extends Thread{
    private final Mostrador mostrador;
    private final Cuenta cuenta;
    private final List<Cliente> clientes;
    private final List<String> sabores;

    public Pizzero(Mostrador mostrador, Cuenta cuenta, List<Cliente> clientes, List<String> sabores, String nombre) {
        super(nombre);
        this.mostrador = mostrador;
        this.cuenta = cuenta;
        this.clientes = clientes;
        this.sabores = sabores;
    }

    @Override
    public void run() {
        Random  random = new Random();
        try{
            while(getMostrador().isCocinaAbierta()){
                Thread.sleep(800);
               if (mostrador.isCocinaAbierta()){
                   Cliente clienteGuardado = clientes.get(random.nextInt(clientes.size()));
                   String saborGuardado =  sabores.get(random.nextInt(sabores.size()));
                   Pizza pizzaGuardada = new Pizza(clienteGuardado, saborGuardado);
                   boolean seDejo = mostrador.dejarPizza(pizzaGuardada);
                   if (seDejo){
                       cuenta.sumarPizzasCocinadas();
                   }
               }
            }

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public Mostrador getMostrador() {
        return mostrador;
    }

    public Cuenta getCuenta() {
        return cuenta;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }
    public List<String> getSabores() {
        return sabores;
    }
}
