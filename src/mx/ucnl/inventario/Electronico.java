package mx.ucnl.inventario;

import java.math.BigDecimal;

/** Hereda de Producto y anade la marca y los meses de garantia. */
public final class Electronico extends Producto {
    private final String marca;
    private final int mesesGarantia;

    public Electronico(String codigo, String nombre, BigDecimal precio, int cantidad,
                       String marca, int mesesGarantia) {
        super(codigo, nombre, precio, cantidad);
        this.marca = textoObligatorio(marca, "Marca");
        if (mesesGarantia < 0) throw new IllegalArgumentException("La garantia no puede ser negativa.");
        this.mesesGarantia = mesesGarantia;
    }

    @Override public String obtenerTipo() { return "Electronico"; }
    @Override public String obtenerDetalles() {
        return "Marca: " + marca + "; garantia: " + mesesGarantia + " meses.";
    }
}
