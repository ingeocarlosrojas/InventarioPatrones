package patrones.builder;

import modelos.Producto;
import patrones.abstractfactory.CategoriaFactory;

public class ProductoBuilder {
    private String nombre;
    private double precio;
    private int cantidad;
    private String atributo;
    private CategoriaFactory factory;

    public ProductoBuilder setNombre(String nombre) { this.nombre = nombre; return this; }
    public ProductoBuilder setPrecio(double precio) { this.precio = precio; return this; }
    public ProductoBuilder setCantidad(int cantidad) { this.cantidad = cantidad; return this; }
    public ProductoBuilder setAtributo(String atributo) { this.atributo = atributo; return this; }
    public ProductoBuilder setFactory(CategoriaFactory factory) { this.factory = factory; return this; }

    public Producto build() {
        return factory.crearProducto(nombre, precio, cantidad, atributo);
    }
}