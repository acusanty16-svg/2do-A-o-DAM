package ejemploCerrojos;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CuentaBancaria {
    private static int saldo = 500;
    private static final Lock cerrojo = new ReentrantLock();
    private static void retirarDinero (int cantidad){
        cerrojo.lock();
        try{
            if (saldo >= cantidad){
                saldo-= cantidad;
                System.out.println("==Retirando dinero "+cantidad);
            }else{
                System.out.println("==No hay saldo suficiente...");
            }

        }finally {
            cerrojo.unlock();
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Thread hilo1 = new Thread(()->{retirarDinero(100);});
        Thread hilo2 = new Thread(()->{retirarDinero(600);});

        hilo1.start();
        hilo2.start();

        hilo1.join();
        hilo2.join();

        System.out.println("==Saldo final: "+saldo);
    }
}
