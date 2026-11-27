package ejemploContadorAtomico;

import ejemploVolatile.ContadorAtomico;

public class HiloContadorA extends Thread{
    private final ContadorAtomico contador;

    public HiloContadorA(ContadorAtomico contador, String nombre){
        super(nombre);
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
