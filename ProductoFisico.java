// HERENCIA: hereda de Producto
public class ProductoFisico extends Producto {

    private double costoEnvio;

    public ProductoFisico(String nombre, double precioBase, double costoEnvio) {
        super(nombre, precioBase); // llama al constructor padre
        this.costoEnvio = costoEnvio;
    }

    // POLIMORFISMO: su propia versión de calcularPrecio
    @Override
    public double calcularPrecio() {
        return getPrecioBase() + costoEnvio;
    }

    @Override
    public String descripcion() {
        return "[Fisico] " + getNombre() +
               " | Base: $" + getPrecioBase() +
               " | Envio: $" + costoEnvio;
    }
}