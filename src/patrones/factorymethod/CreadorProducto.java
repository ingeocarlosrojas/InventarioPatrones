package patrones.factorymethod;

import modelos.Producto;

public abstract class CreadorProducto {
    public abstract Producto crear(String nombre, double precio, int cantidad, String atributo);
}