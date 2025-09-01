package modelos;

public class Herramienta extends Producto {
    private String material;

    public Herramienta(String nombre, double precio, int cantidad, String material) {
        super(nombre, precio, cantidad);
        this.material = material;
    }

    public String getMaterial() { return material; }

    @Override
    public Producto clonar() {
        return new Herramienta(nombre, precio, cantidad, material);
    }

    @Override
    public String toString() {
        return "[Herramienta] " + super.toString() + " | Material: " + material;
    }
}