package patrones.abstractfactory;

import modelos.Producto;
import modelos.Herramienta;

public class HerramientaFactory implements CategoriaFactory {
    @Override
    public Producto crearProducto(String nombre, double precio, int cantidad, String material) {
        return new Herramienta(nombre, precio, cantidad, material);
    }
}