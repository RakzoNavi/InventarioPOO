package mx.ucnl.inventario;

import java.math.BigDecimal;
import java.util.Locale;

/**
 * Clase abstracta: re�ne el estado y las operaciones comunes.
 * No se instancia directamente; sus clases derivadas completan los m�todos abstractos.
 */
public abstract class Producto implements Valorable {
    private final String codigo;
    private final String nombre;
    private final BigDecimal precio;
    private int cantidad;

    protected Producto(String codigo, String nombre, BigDecimal precio, int cantidad) {
        this.codigo = textoObligatorio(codigo, "C�digo").toUpperCase(Locale.ROOT);
        this.nombre = textoObligatorio(nombre, "Nombre");
        if (precio == null || precio.signum() < 0 || precio.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("El precio debe ser no negativo y tener m�ximo dos decimales.");
        }
        if (cantidad < 0) throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        this.precio = precio.setScale(2);
        this.cantidad = cantidad;
    }

    protected static String textoObligatorio(String texto, String campo) {
        if (texto == null || texto.isBlank()) throw new IllegalArgumentException(campo + " es obligatorio.");
        return texto.trim();
    }

    // Cada subclase implementa la misma operaci�n con su comportamiento particular.
    public abstract String obtenerTipo();
    public abstract String obtenerDetalles();

    /** Implementaci�n compartida del contrato Valorable; BigDecimal evita errores de redondeo binario. */
    @Override
    public BigDecimal calcularValorInventario() {
        return precio.multiply(BigDecimal.valueOf(cantidad));
    }

    public void agregarExistencias(int unidades) {
        if (unidades <= 0) throw new IllegalArgumentException("Las unidades deben ser mayores que cero.");
        if (unidades > Integer.MAX_VALUE - cantidad) throw new IllegalArgumentException("Cantidad fuera de rango.");
        cantidad += unidades;
    }

    public void retirarExistencias(int unidades) {
        if (unidades <= 0) throw new IllegalArgumentException("Las unidades deben ser mayores que cero.");
        if (unidades > cantidad) throw new IllegalArgumentException("Existencias insuficientes.");
        cantidad -= unidades;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public BigDecimal getPrecio() { return precio; }
    public int getCantidad() { return cantidad; }

    /** La llamada a obtenerDetalles se resuelve seg�n la clase real del objeto. */
    @Override
    public String toString() {
        return String.format("%s | %s | %s | Precio: $%s | Stock: %d | Valor: $%s%n  %s",
                codigo, nombre, obtenerTipo(), precio.toPlainString(), cantidad,
                calcularValorInventario().toPlainString(), obtenerDetalles());
    }
}
