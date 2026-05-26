// HERENCIA: hereda de Producto
public class ProductoDigital extends Producto {

    private double descuento; // ejemplo: 0.20 = 20%

    public ProductoDigital(String nombre, double precioBase, double descuento) {
        super(nombre, precioBase);
        this.descuento = descuento;
    }

    // POLIMORFISMO: comportamiento diferente al de ProductoFisico
    @Override
    public double calcularPrecio() {
        return getPrecioBase() * (1 - descuento);
    }

    @Override
    public String descripcion() {
        return "[Digital] " + getNombre() +
               " | Base: $" + getPrecioBase() +
               " | Descuento: " + (int)(descuento * 100) + "%";
    }
}