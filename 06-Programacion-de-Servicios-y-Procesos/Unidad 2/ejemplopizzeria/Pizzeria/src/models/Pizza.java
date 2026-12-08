package models;

public class Pizza {
    private static int contador= 1;
    private final int id;
    private String nombre;
    private final Cliente cliente;
    private String direccion;



    public Pizza(Cliente cliente, String nombre) {
        this.cliente = cliente;
        direccion = cliente.getDireccion();
        this.nombre = nombre;
        this.id = contador++;
    }

    public String getNombre() {
        return nombre;
    }

    public int getId(){
        return id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Cliente getCliente() {
        return cliente;
    }


    @Override
    public String toString() {
        return "La pizza " + nombre + '\'' +
                " debe ir a: " + direccion + ". " +
                "El nombre del cliente es: " + cliente.getNombre();
    }
}
