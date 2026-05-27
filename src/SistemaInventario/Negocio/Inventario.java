package SistemaInventario.Negocio;

import SistemaInventario.Modelo.Producto;
import java.util.ArrayList;

public class Inventario {

    private ArrayList<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
        } else {
            for (Producto producto : productos) {
                producto.mostrarInformacion();
                System.out.println("--------------------------");
            }
        }
    }

    public Producto buscarProducto(String codigo) {
        for (Producto producto : productos) {
            if (producto.getCodigo().equalsIgnoreCase(codigo)) {
                return producto;
            }
        }
        return null;
    }

    public double calcularValorTotal() {
        double total = 0;

        for (Producto producto : productos) {
            total = total + producto.calcularSubtotal();
        }

        return total;
    }
}