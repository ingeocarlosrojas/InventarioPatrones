package modelos;

public class Alimento extends Producto {
    private String fechaVencimiento;

    public Alimento(String nombre, double precio, int cantidad, String fechaVencimiento) {
        super(nombre, precio, cantidad);
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getFechaVencimiento() { return fechaVencimiento; }

    @Override
    public Producto clonar() {
        return new Alimento(nombre, precio, cantidad, fechaVencimiento);
    }

    @Override
    public String toString() {
        return "[Alimento] " + super.toString() + " | Vence: " + fechaVencimiento;
    }
}