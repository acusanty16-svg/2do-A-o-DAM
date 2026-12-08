package models;

public class Repartidor extends Thread{
    private final Mostrador mostrador;
    private final Cuenta cuenta;

    public Repartidor(Mostrador mostrador, Cuenta cuenta, String nombre) {
        super(nombre);
        this.mostrador = mostrador;
        this.cuenta = cuenta;
    }

    @Override
    public void run() {
        try{
        while (true) {
            Pizza pizza = mostrador.recogerPizza();
            if (pizza == null) {
                break;
            }
            Thread.sleep(1300);
            pizza.getCliente().entregarPizza(pizza);
            cuenta.sumarPizzasEntregadas();
        }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public Mostrador getMostrador() {
        return mostrador;
    }

    public Cuenta getCuenta() {
        return cuenta;
    }
}
