package main;

import java.util.Scanner;
import modelos.Producto;
import patrones.builder.ProductoBuilder;
import patrones.factorymethod.CreadorConcreto;
import patrones.factorymethod.CreadorProducto;
import patrones.abstractfactory.*;
import patrones.singleton.Inventario;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventario inventario = Inventario.getInstance();

        while (true) {
            System.out.println("\n--- MENU INVENTARIO ---");
            System.out.println("1. Agregar producto");
            System.out.println("2. Mostrar inventario");
            System.out.println("3. Clonar producto");
            System.out.println("4. Eliminar producto");
            System.out.println("0. Salir");
            System.out.print("Seleccione opcion: ");
            int op = sc.nextInt();
            sc.nextLine();

            if (op == 0) break;

            switch (op) {
                case 1:
                    System.out.println("Seleccione categoría: 1) Electrónica 2) Ropa 3) Alimento 4) Herramienta 5) Juguete");
                    int cat = sc.nextInt(); sc.nextLine();

                    CategoriaFactory factory = null;
                    String atributo = "";
                    switch (cat) {
                        case 1: factory = new ElectronicaFactory(); System.out.print("Garantía: "); atributo = sc.nextLine(); break;
                        case 2: factory = new RopaFactory(); System.out.print("Material: "); atributo = sc.nextLine(); break;
                        case 3: factory = new AlimentoFactory(); System.out.print("Fecha de vencimiento: (YYYY-MM-DD)"); atributo = sc.nextLine(); break;
                        case 4: factory = new HerramientaFactory(); System.out.print("Material: "); atributo = sc.nextLine(); break;
                        case 5: factory = new JugueteFactory(); System.out.print("Edad mínima: "); atributo = sc.nextLine(); break;
                        default: System.out.println("Opción inválida"); continue;
                    }

                    System.out.print("Nombre: "); String nombre = sc.nextLine();
                    System.out.print("Precio: "); double precio = sc.nextDouble();
                    System.out.print("Cantidad: "); int cantidad = sc.nextInt(); sc.nextLine();

                    ProductoBuilder builder = new ProductoBuilder()
                            .setNombre(nombre)
                            .setPrecio(precio)
                            .setCantidad(cantidad)
                            .setAtributo(atributo)
                            .setFactory(factory);

                    CreadorProducto creador = new CreadorConcreto(factory);
                    Producto producto = builder.build();

                    inventario.agregarProducto(producto);
                    System.out.println("Producto agregado!");
                    break;

                case 2:
                    inventario.mostrarInventario();
                    break;

                case 3:
                    inventario.mostrarInventario();
                    System.out.print("Ingrese nombre del producto a clonar: ");
                    String nombreClonar = sc.nextLine();
                    boolean encontrado = false;
                    for (Producto p : inventario.productos) {
                        if (p.getNombre().equalsIgnoreCase(nombreClonar)) {
                            Producto clon = p.clonar();
                            inventario.agregarProducto(clon);
                            System.out.println("Producto clonado!");
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) System.out.println("Producto no encontrado.");
                    break;

                case 4:
                    inventario.mostrarInventario();
                    System.out.print("Ingrese nombre del producto a eliminar: ");
                    String nombreEliminar = sc.nextLine();
                    inventario.eliminarProducto(nombreEliminar);
                    break;
            }
        }

        sc.close();
    }
}