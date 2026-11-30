package mx.ucnl.inventario;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Administra referencias Producto sin depender de las clases concretas. */
public final class Inventario {
    private final Map<String, Producto> productos = new LinkedHashMap<>();

    public void registrar(Producto producto) {
        if (producto == null) throw new IllegalArgumentException("El producto es obligatorio.");
        if (productos.putIfAbsent(producto.getCodigo(), producto) != null) {
            throw new IllegalArgumentException("Ya existe un producto con ese c�digo.");
        }
    }

    public Producto buscar(String codigo) {
        String clave = Producto.textoObligatorio(codigo, "C�digo").toUpperCase(Locale.ROOT);
        Producto producto = productos.get(clave);
        if (producto == null) throw new IllegalArgumentException("No se encontr� el producto: " + clave);
        return producto;
    }

    public List<Producto> listar() {
        return Collections.unmodifiableList(new ArrayList<>(productos.values()));
    }

    public void eliminar(String codigo) { productos.remove(buscar(codigo).getCodigo()); }

    public BigDecimal calcularValorTotal() {
        BigDecimal total = new BigDecimal("0.00");
        // Polimorfismo por interfaz: todos los productos cumplen el contrato Valorable.
        for (Valorable producto : productos.values()) {
            total = total.add(producto.calcularValorInventario());
        }
        return total;
    }
}
