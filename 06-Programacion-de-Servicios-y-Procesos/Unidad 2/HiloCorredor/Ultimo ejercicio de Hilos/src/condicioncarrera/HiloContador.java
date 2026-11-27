package condicioncarrera;

public class HiloContador extends Thread{
    private final Contador contador;

    public HiloContador (Contador contador, String nombre){
        super(nombre);
        this.contador = contador;
    }
    public HiloContador(Contador contador) {
        this.contador = contador;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10000; i++) {
            contador.incrementar();
        }
        System.out.println(this.getName()+ " Ha terminado!!");
    }
}
