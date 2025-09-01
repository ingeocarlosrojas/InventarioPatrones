package patrones.abstractfactory;

import modelos.Producto;
import modelos.Juguete;

public class JugueteFactory implements CategoriaFactory {
    @Override
    public Producto crearProducto(String nombre, double precio, int cantidad, String edadMinima) {
        return new Juguete(nombre, precio, cantidad, edadMinima);
    }
}