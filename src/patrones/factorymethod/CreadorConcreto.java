package patrones.factorymethod;

import modelos.Producto;
import patrones.abstractfactory.CategoriaFactory;

public class CreadorConcreto extends CreadorProducto {
    private CategoriaFactory factory;

    public CreadorConcreto(CategoriaFactory factory) { this.factory = factory; }

    @Override
    public Producto crear(String nombre, double precio, int cantidad, String atributo) {
        return factory.crearProducto(nombre, precio, cantidad, atributo);
    }
}