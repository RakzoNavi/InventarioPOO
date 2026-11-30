package mx.ucnl.inventario;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Pruebas autom�ticas sin librer�as externas. Un fallo termina con c�digo distinto de cero. */
public final class PruebasInventario {
    private static int aprobadas;

    public static void main(String[] args) {
        Producto e = new Electronico(" e01 ", "Radio", new BigDecimal("500"), 4, "Marca A", 12);
        Producto a = new Alimento("A01", "Arroz", new BigDecimal("30"), 10, LocalDate.of(2027, 12, 31));
        Producto r = new Ropa("R01", "Playera", new BigDecimal("200"), 5, "CH", "Algod�n");
        List<Producto> productos = List.of(e, a, r);
        verificar("Despacho din�mico de los tres tipos", productos.stream().map(Producto::obtenerTipo).toList()
                .equals(List.of("Electr�nico", "Alimento", "Ropa")));
        verificar("Detalles propios del electr�nico", productos.get(0).obtenerDetalles().contains("12 meses"));
        verificar("Detalles propios del alimento", productos.get(1).obtenerDetalles().contains("2027-12-31"));
        verificar("Detalles propios de ropa", productos.get(2).obtenerDetalles().contains("CH"));
        Valorable valorable = e;
        verificar("Contrato de interfaz Valorable", valorable.calcularValorInventario().compareTo(new BigDecimal("2000")) == 0);
        Inventario inv = new Inventario();
        productos.forEach(inv::registrar);
        verificar("Total inicial exacto", inv.calcularValorTotal().compareTo(new BigDecimal("3300")) == 0);
        verificar("B�squeda normalizada", inv.buscar(" e01 ") == e);
        rechaza("C�digo duplicado", () -> inv.registrar(new Ropa("e01", "Otra", BigDecimal.ONE, 1, "M", "Lana")));
        a.agregarExistencias(5);
        verificar("Entrada de inventario", a.getCantidad() == 15);
        e.retirarExistencias(1);
        verificar("Salida de inventario", e.getCantidad() == 3);
        verificar("Total despu�s de movimientos", inv.calcularValorTotal().compareTo(new BigDecimal("2950")) == 0);
        rechaza("Salida superior a stock", () -> e.retirarExistencias(999));
        verificar("Stock intacto tras rechazo", e.getCantidad() == 3);
        rechaza("Entrada cero", () -> a.agregarExistencias(0));
        rechaza("Salida negativa", () -> a.retirarExistencias(-1));
        rechaza("Precio negativo", () -> new Ropa("X", "X", new BigDecimal("-1"), 1, "M", "Lana"));
        rechaza("Precio con fracci�n de centavo", () -> new Ropa("X", "X", new BigDecimal("1.001"), 1, "M", "Lana"));
        rechaza("Stock inicial negativo", () -> new Ropa("X", "X", BigDecimal.ONE, -1, "M", "Lana"));
        rechaza("Nombre vac�o", () -> new Ropa("X", " ", BigDecimal.ONE, 1, "M", "Lana"));
        rechaza("Garant�a negativa", () -> new Electronico("X", "X", BigDecimal.ONE, 1, "Marca", -1));
        rechaza("C�digo inexistente", () -> inv.buscar("NO-EXISTE"));
        rechaza("Producto nulo", () -> inv.registrar(null));
        verificar("Caducidad antes de la fecha l�mite", !((Alimento) a).estaVencido(LocalDate.of(2027, 12, 30)));
        verificar("Caducidad en la fecha l�mite", !((Alimento) a).estaVencido(LocalDate.of(2027, 12, 31)));
        verificar("Caducidad despu�s de la fecha l�mite", ((Alimento) a).estaVencido(LocalDate.of(2028, 1, 1)));
        Producto limite = new Ropa("L", "L�mite", BigDecimal.ONE, Integer.MAX_VALUE, "M", "Lana");
        rechaza("Desbordamiento de stock", () -> limite.agregarExistencias(1));
        e.retirarExistencias(3);
        verificar("Salida que agota existencias", e.getCantidad() == 0);
        inv.eliminar("R01");
        verificar("Eliminaci�n", inv.listar().size() == 2);
        verificar("Total de inventario vac�o", new Inventario().calcularValorTotal().compareTo(BigDecimal.ZERO) == 0);
        System.out.println("RESULTADO: " + aprobadas + " pruebas aprobadas; 0 fallos.");
    }

    private static void verificar(String nombre, boolean condicion) {
        if (!condicion) throw new AssertionError("FALLO: " + nombre);
        aprobadas++;
        System.out.println("OK " + aprobadas + ": " + nombre);
    }

    private static void rechaza(String nombre, Runnable operacion) {
        try { operacion.run(); }
        catch (IllegalArgumentException esperado) { verificar(nombre, true); return; }
        throw new AssertionError("FALLO: no se rechaz� " + nombre);
    }
}
