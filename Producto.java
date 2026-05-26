// ABSTRACCIÓN: clase abstracta, no se puede instanciar directamente
public abstract class Producto {

    // ENCAPSULAMIENTO: atributos privados
    private String nombre;
    private double precioBase;

    public Producto(String nombre, double precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    // Getters y Setter con validación
    public String getNombre() {
        return nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double valor) {
        if (valor < 0) {
            System.out.println("  Error: el precio no puede ser negativo.");
        } else {
            this.precioBase = valor;
        }
    }

    // ABSTRACCIÓN: método abstracto, cada subclase lo implementa diferente
    public abstract double calcularPrecio();

    public abstract String descripcion();

    @Override
    public String toString() {
        return getNombre() + " — $" + String.format("%.2f", calcularPrecio());
    }
}