package mx.ucnl.inventario;

import java.math.BigDecimal;

/** Clase derivada que agrega talla y material. */
public final class Ropa extends Producto {
    private final String talla;
    private final String material;

    public Ropa(String codigo, String nombre, BigDecimal precio, int cantidad, String talla, String material) {
        super(codigo, nombre, precio, cantidad);
        this.talla = textoObligatorio(talla, "Talla");
        this.material = textoObligatorio(material, "Material");
    }

    @Override public String obtenerTipo() { return "Ropa"; }
    @Override public String obtenerDetalles() { return "Talla: " + talla + "; material: " + material + "."; }
}
