package ejemploProductorConsumidor;

public class Paquete {
    private int codigo;
    private static int numeroPaquetes =0;

    public Paquete(){
        this.codigo = ++numeroPaquetes;
    }

    @Override
    public String toString() {
        return "Paquete{" +
                "codigo=" + codigo +
                '}';
    }
}
