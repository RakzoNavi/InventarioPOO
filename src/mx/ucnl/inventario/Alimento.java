package mx.ucnl.inventario;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/** Clase derivada que incorpora una fecha de caducidad. */
public final class Alimento extends Producto {
    private final LocalDate fechaCaducidad;

    public Alimento(String codigo, String nombre, BigDecimal precio, int cantidad, LocalDate fechaCaducidad) {
        super(codigo, nombre, precio, cantidad);
        this.fechaCaducidad = Objects.requireNonNull(fechaCaducidad, "La fecha de caducidad es obligatoria.");
    }

    /** Una fecha de referencia permite probar la caducidad de forma reproducible. */
    public boolean estaVencido(LocalDate fechaReferencia) {
        return fechaCaducidad.isBefore(Objects.requireNonNull(fechaReferencia));
    }

    @Override public String obtenerTipo() { return "Alimento"; }
    @Override public String obtenerDetalles() { return "Caducidad: " + fechaCaducidad + "."; }
}
