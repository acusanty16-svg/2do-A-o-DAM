import java.util.ArrayList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Restaurante {

    // Cola FIFO thread-safe y bloqueante. Ahorra programar un Almacen manual con wait()/notify():
    // si está vacía, take() bloquea al hilo hasta que otro meta un pedido con put().
    private BlockingQueue<Pedido> colaPedidos = new LinkedBlockingQueue<>(5);

    // Contador seguro para que varios hilos sumen a la vez sin perder incrementos.
    // Hace operaciones atómicas (indivisibles) como incrementAndGet() sin necesidad de synchronized.
    private AtomicInteger contadorPedidosCompletados = new AtomicInteger(0);

    // Garantiza visibilidad: obliga a leer y escribir siempre en memoria principal (sin caché local).
    // Si un hilo cambia abierto a false, el resto de hilos ven el cambio al instante.
    private volatile boolean abierto = true;

    private ArrayList<Pedido> pedidosCompletados = new ArrayList<Pedido>();

    //Metodo usado por los hilos cliente
    public void recibirPedido(Pedido pedido) {
        if (abierto) {
            colaPedidos.add(pedido);
            System.out.println("[INFO] Nuevo Pedido: "+pedido);
        }
    }

    //Metodo usado por los hilos cocineros
    public Pedido obtenerPedidos() throws InterruptedException {
        return colaPedidos.take();
    }

    //Metodo usado por los hilos cocineros
    public void completarPedido(Pedido pedido) {
        contadorPedidosCompletados.incrementAndGet();
        synchronized (pedidosCompletados){
            pedidosCompletados.add(pedido);
        }
        System.out.println("[INFO] Pedido completado: "+pedido);
    }

    //cerrar restarante
    public void cerrarRestaurante(){
        abierto = false;
    }

    public boolean isAbierto() {
        return abierto;
    }
}


