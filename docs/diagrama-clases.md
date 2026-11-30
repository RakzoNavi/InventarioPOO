# Diagrama de clases

```mermaid
classDiagram
direction TB
class Valorable {
  <<interface>>
  +calcularValorInventario() BigDecimal
}
class Producto {
  <<abstract>>
  -String codigo
  -String nombre
  -BigDecimal precio
  -int cantidad
  +obtenerTipo() String*
  +obtenerDetalles() String*
  +calcularValorInventario() BigDecimal
  +agregarExistencias(int) void
  +retirarExistencias(int) void
}
class Electronico {
  -String marca
  -int mesesGarantia
  +obtenerTipo() String
  +obtenerDetalles() String
}
class Alimento {
  -LocalDate fechaCaducidad
  +estaVencido(LocalDate) boolean
  +obtenerTipo() String
  +obtenerDetalles() String
}
class Ropa {
  -String talla
  -String material
  +obtenerTipo() String
  +obtenerDetalles() String
}
class Inventario {
  -Map~String,Producto~ productos
  +registrar(Producto) void
  +buscar(String) Producto
  +listar() List~Producto~
  +eliminar(String) void
  +calcularValorTotal() BigDecimal
}
class Main {
  +main(String[]) void
}
Valorable <|.. Producto
Producto <|-- Electronico
Producto <|-- Alimento
Producto <|-- Ropa
Inventario "1" o-- "0..*" Producto : agrupa
Main ..> Inventario : utiliza
```

El tri�ngulo continuo indica herencia; el tri�ngulo con l�nea discontinua indica realizaci�n de interfaz. El rombo vac�o representa agregaci�n: los productos pueden existir fuera del inventario. El asterisco identifica m�todos abstractos. Se omiten constructores, getters y clases auxiliares de pruebas para facilitar la lectura.
