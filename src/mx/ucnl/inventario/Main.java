package mx.ucnl.inventario;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/** Punto de entrada. Ejecutar con --demo para una demostraci�n sin capturar datos. */
public final class Main {
    private final Scanner teclado;
    private final Inventario inventario = crearEjemplo();

    private Main(Scanner teclado) { this.teclado = teclado; }

    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            Main app = new Main(teclado);
            if (args.length > 0 && "--demo".equals(args[0])) app.demostrar();
            else app.menu();
        }
    }

    private static Inventario crearEjemplo() {
        Inventario inventario = new Inventario();
        inventario.registrar(new Electronico("E001", "Aud�fonos", new BigDecimal("500.00"), 4, "Gen�rica", 12));
        inventario.registrar(new Alimento("A001", "Arroz 1 kg", new BigDecimal("30.00"), 10, LocalDate.of(2027, 12, 31)));
        inventario.registrar(new Ropa("R001", "Playera", new BigDecimal("200.00"), 5, "CH", "Algod�n"));
        return inventario;
    }

    private void listar() {
        System.out.println("\nINVENTARIO");
        if (inventario.listar().isEmpty()) System.out.println("Sin productos registrados.");
        // Una referencia Producto llama m�todos sobrescritos sin instanceof ni conversiones.
        for (Producto producto : inventario.listar()) System.out.println(producto);
        System.out.println("Valor total: $" + inventario.calcularValorTotal().toPlainString());
    }

    private void demostrar() {
        System.out.println("DEMOSTRACI�N DE POLIMORFISMO - InventarioPOO");
        listar();
        inventario.buscar("A001").agregarExistencias(5);
        inventario.buscar("E001").retirarExistencias(1);
        System.out.println("\nMovimiento: entrada de 5 bolsas de arroz y salida de 1 aud�fono.");
        listar();
        try { inventario.buscar("E001").retirarExistencias(999); }
        catch (IllegalArgumentException ex) { System.out.println("Validaci�n esperada: " + ex.getMessage()); }
    }

    private void menu() {
        System.out.println("SISTEMA DE GESTI�N DE INVENTARIOS");
        System.out.println("Datos de ejemplo cargados. Los cambios se conservan solo durante esta ejecuci�n.");
        while (teclado.hasNextLine()) {
            System.out.println("\n1. Listar\n2. Registrar producto\n3. Buscar\n4. Entrada\n5. Salida\n6. Eliminar\n7. Demostrar polimorfismo\n0. Salir");
            try {
                switch (leer("Opci�n")) {
                    case "1" -> listar();
                    case "2" -> registrar();
                    case "3" -> System.out.println(inventario.buscar(leer("C�digo")));
                    case "4" -> {
                        Producto producto = inventario.buscar(leer("C�digo"));
                        producto.agregarExistencias(entero("Unidades de entrada"));
                        System.out.println("Entrada registrada. Stock: " + producto.getCantidad());
                    }
                    case "5" -> {
                        Producto producto = inventario.buscar(leer("C�digo"));
                        producto.retirarExistencias(entero("Unidades de salida"));
                        System.out.println("Salida registrada. Stock: " + producto.getCantidad());
                    }
                    case "6" -> { inventario.eliminar(leer("C�digo")); System.out.println("Producto eliminado."); }
                    case "7" -> {
                        for (Producto producto : inventario.listar()) {
                            System.out.println(producto.obtenerTipo() + " -> " + producto.obtenerDetalles());
                        }
                    }
                    case "0" -> { System.out.println("Programa finalizado."); return; }
                    default -> System.out.println("Opci�n no v�lida.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Error: captura un n�mero v�lido; usa punto decimal para el precio.");
            } catch (DateTimeParseException ex) {
                System.out.println("Error: la fecha debe existir y usar el formato AAAA-MM-DD.");
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            } catch (FinDeEntrada ex) { return; }
        }
    }

    private void registrar() {
        String tipo = leer("Tipo: 1 Electr�nico, 2 Alimento, 3 Ropa");
        if (!tipo.matches("[123]")) throw new IllegalArgumentException("Tipo no v�lido.");
        String codigo = leer("C�digo");
        String nombre = leer("Nombre");
        BigDecimal precio = new BigDecimal(leer("Precio unitario"));
        int cantidad = entero("Cantidad inicial");
        Producto producto = switch (tipo) {
            case "1" -> new Electronico(codigo, nombre, precio, cantidad, leer("Marca"), entero("Meses de garant�a"));
            case "2" -> new Alimento(codigo, nombre, precio, cantidad, LocalDate.parse(leer("Caducidad AAAA-MM-DD")));
            default -> new Ropa(codigo, nombre, precio, cantidad, leer("Talla"), leer("Material"));
        };
        inventario.registrar(producto);
        System.out.println("Producto registrado.");
    }

    private String leer(String mensaje) {
        System.out.print(mensaje + ": ");
        if (!teclado.hasNextLine()) throw new FinDeEntrada();
        return teclado.nextLine().trim();
    }

    private int entero(String mensaje) { return Integer.parseInt(leer(mensaje)); }
    private static final class FinDeEntrada extends RuntimeException {
        private static final long serialVersionUID = 1L;
    }
}
