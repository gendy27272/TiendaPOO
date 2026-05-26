public class Main {
    public static void main(String[] args) {

        System.out.println("=== SISTEMA DE TIENDA - Demo POO ===\n");

        // Crear productos (Herencia + Abstracción)
        ProductoFisico laptop  = new ProductoFisico("Laptop Lenovo", 800, 15);
        ProductoDigital curso  = new ProductoDigital("Curso de Java", 50, 0.20);

        // ENCAPSULAMIENTO: cambiar precio con setter validado
        System.out.println("[Encapsulamiento]");
        curso.setPrecioBase(60);
        System.out.println("  Nuevo precio base del curso: $" + curso.getPrecioBase());
        curso.setPrecioBase(-10); // intento inválido

        // POLIMORFISMO: misma llamada, resultado diferente según tipo
        System.out.println("\n[Polimorfismo] calcularPrecio() en cada objeto:");
        Producto[] productos = { laptop, curso };
        for (Producto p : productos) {
            System.out.printf("  %-20s -> $%.2f%n",
                p.getClass().getSimpleName(), p.calcularPrecio());
        }

        // Carrito usa polimorfismo internamente
        System.out.println("\n[Carrito]");
        Carrito carrito = new Carrito();
        carrito.agregar(laptop);
        carrito.agregar(curso);
        carrito.mostrar();

        carrito.eliminar("Curso de Java");
        carrito.mostrar();
    }
}