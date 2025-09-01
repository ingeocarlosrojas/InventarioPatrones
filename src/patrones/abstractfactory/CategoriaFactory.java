package patrones.abstractfactory;

import modelos.Producto;

public interface CategoriaFactory {
    Producto crearProducto(String nombre, double precio, int cantidad, String atributo);
}