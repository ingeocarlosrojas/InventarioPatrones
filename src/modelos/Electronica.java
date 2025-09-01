package modelos;

public class Electronica extends Producto {
    private String garantia;

    public Electronica(String nombre, double precio, int cantidad, String garantia) {
        super(nombre, precio, cantidad);
        this.garantia = garantia;
    }

    public String getGarantia() { return garantia; }

    @Override
    public Producto clonar() {
        return new Electronica(nombre, precio, cantidad, garantia);
    }

    @Override
    public String toString() {
        return "[Electrónica] " + super.toString() + " | Garantía: " + garantia;
    }
}