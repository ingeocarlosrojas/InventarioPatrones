package modelos;

public class Juguete extends Producto {
    private String edadMinima;

    public Juguete(String nombre, double precio, int cantidad, String edadMinima) {
        super(nombre, precio, cantidad);
        this.edadMinima = edadMinima;
    }

    public String getEdadMinima() { return edadMinima; }

    @Override
    public Producto clonar() {
        return new Juguete(nombre, precio, cantidad, edadMinima);
    }

    @Override
    public String toString() {
        return "[Juguete] " + super.toString() + " | Edad mínima: " + edadMinima;
    }
}