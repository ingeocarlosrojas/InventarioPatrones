package patrones.singleton;

import modelos.Producto;
import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private static Inventario instancia;
    public List<Producto> productos;

    private Inventario() {
        productos = new ArrayList<>();
    }

    public static Inventario getInstance() {
        if (instancia == null) {
            instancia = new Inventario();
        }
        return instancia;
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public void mostrarInventario() {
        if (productos.isEmpty()) {
            System.out.println("Inventario vacío.");
        } else {
            for (Producto p : productos) {
                System.out.println(p);
            }
        }
    }

    public void eliminarProducto(String nombre) {
        Producto encontrado = null;
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                encontrado = p;
                break;
            }
        }
        if (encontrado != null) {
            productos.remove(encontrado);
            System.out.println("Producto eliminado: " + nombre);
        } else {
            System.out.println("Producto no encontrado: " + nombre);
        }
    }
}