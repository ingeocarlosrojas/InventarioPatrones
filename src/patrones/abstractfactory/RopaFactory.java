package patrones.abstractfactory;

import modelos.Producto;
import modelos.Ropa;

public class RopaFactory implements CategoriaFactory {
    @Override
    public Producto crearProducto(String nombre, double precio, int cantidad, String material) {
        return new Ropa(nombre, precio, cantidad, material);
    }
}