package patrones.abstractfactory;

import modelos.Producto;
import modelos.Alimento;

public class AlimentoFactory implements CategoriaFactory {
    @Override
    public Producto crearProducto(String nombre, double precio, int cantidad, String fechaVencimiento) {
        return new Alimento(nombre, precio, cantidad, fechaVencimiento);
    }
}