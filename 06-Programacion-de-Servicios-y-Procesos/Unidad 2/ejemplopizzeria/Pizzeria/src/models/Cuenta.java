package models;

public class Cuenta {
    private int pizzasCocinadas;
    private int pizzasEntregadas;

    public synchronized void sumarPizzasCocinadas(){
        pizzasCocinadas++;
    }
    public synchronized void sumarPizzasEntregadas(){
        pizzasEntregadas++;
    }

    public synchronized int getPizzasCocinadas() {
        return pizzasCocinadas;
    }
    public synchronized int getPizzasEntregadas() {
        return pizzasEntregadas;
    }
    public synchronized void mostrarInfo(){
        System.out.println("Pizzas Cocinadas: " + pizzasCocinadas);
        System.out.println("Pizzas Entregadas: " + pizzasEntregadas);
    }
}
