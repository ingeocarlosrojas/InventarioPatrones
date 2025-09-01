package patrones.abstractfactory;

import modelos.Producto;
import modelos.Electronica;

public class ElectronicaFactory implements CategoriaFactory {
    @Override
    public Producto crearProducto(String nombre, double precio, int cantidad, String garantia) {
        return new Electronica(nombre, precio, cantidad, garantia);
    }
}