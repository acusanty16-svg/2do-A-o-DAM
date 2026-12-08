package ejemploCallable;

import java.util.concurrent.*;

public class ECallable {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        Callable<Integer> tarea = () -> {
            System.out.println("Calculando resultado...");
            Thread.sleep(1000);
            return  10 + 30;
        };
        Future<Integer> resultado = executor.submit(tarea);

        Integer valor = resultado.get();
        System.out.println("Resultado = "+valor);
        executor.shutdown();
    }
}
