package models;

import java.util.LinkedList;

public class Mostrador {
    private final LinkedList<Pizza> colaPizzas;
    private int maxCantidad = 5;
    private boolean cocinaAbierta = true;

    public Mostrador( int maxCantidad) {
        colaPizzas = new LinkedList<>();
        this.maxCantidad = maxCantidad;
    }

    public synchronized boolean isCocinaAbierta(){
        return cocinaAbierta;
        }
    public synchronized boolean dejarPizza(Pizza pizza) throws InterruptedException {
        while(colaPizzas.size()>= maxCantidad && cocinaAbierta){
            System.out.println("EL MESON ESTA LLENO A ESPABILAR REPARTIDOR!!");
            wait();
        }
        if (!cocinaAbierta){
            System.out.println("A ESPIBILAR QUE TE CIERRO EL RESTAURANTE!!");
            return false;
        }
        colaPizzas.add(pizza);
        System.out.println("La cocina sigue abierta y ya tengo la "+pizza.getNombre()+" en la bolsa, marchando");
        notifyAll();
        return true;
    }
    public synchronized Pizza recogerPizza() throws InterruptedException {
        while (colaPizzas.isEmpty() && cocinaAbierta){
            System.out.println("Ya voy jefecito es que mi primer dia es muy duro");
            wait();
        }
        if (colaPizzas.isEmpty()){
            System.out.println("La cocina me cerro y ahora me va a regañar el jefe y ni las horas extra me va a pagar...");
            return null;
        }else {
            Pizza dejarPizza = colaPizzas.removeFirst();
            System.out.println("Ya he dejado la pizza donde "+dejarPizza.getCliente().getNombre()+" y ahora a pitar!!");
            notifyAll();
            return dejarPizza;
        }
    }
    public synchronized void cerrarCocina(){
        cocinaAbierta = false;
        System.out.println("Muy trabajo muchachos, mañana un poquito mas y menos para vacaciones");
        notifyAll();
    }
}
