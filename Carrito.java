import java.util.ArrayList;

// ENCAPSULAMIENTO: la lista interna es privada
public class Carrito {

    private ArrayList<Producto> items = new ArrayList<>();

    public void agregar(Producto p) {
        items.add(p);
        System.out.println("  Agregado: " + p.getNombre());
    }

    public void eliminar(String nombre) {
        items.removeIf(p -> p.getNombre().equals(nombre));
        System.out.println("  Eliminado: " + nombre);
    }

    public double total() {
        double suma = 0;
        // POLIMORFISMO: calcularPrecio() actúa diferente según el tipo
        for (Producto p : items) {
            suma += p.calcularPrecio();
        }
        return suma;
    }

    public void mostrar() {
        System.out.println("\n  --- CARRITO ---");
        for (Producto p : items) {
            System.out.println("  " + p.descripcion());
            System.out.printf("    Precio final: $%.2f%n", p.calcularPrecio());
        }
        System.out.printf("  TOTAL: $%.2f%n%n", total());
    }
}