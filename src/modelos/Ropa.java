package modelos;

public class Ropa extends Producto {
    private String material;

    public Ropa(String nombre, double precio, int cantidad, String material) {
        super(nombre, precio, cantidad);
        this.material = material;
    }

    public String getMaterial() { return material; }

    @Override
    public Producto clonar() {
        return new Ropa(nombre, precio, cantidad, material);
    }

    @Override
    public String toString() {
        return "[Ropa] " + super.toString() + " | Material: " + material;
    }
}