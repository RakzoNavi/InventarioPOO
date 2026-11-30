package mx.ucnl.inventario;

import java.math.BigDecimal;

/** Contrato para cualquier objeto cuyo valor de inventario pueda calcularse. */
public interface Valorable {
    BigDecimal calcularValorInventario();
}
