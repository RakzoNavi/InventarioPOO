# InventarioPOO

Sistema de gestion de inventarios desarrollado en Java 17 para la Actividad formativa 4 de Programacion Orientada a Objetos.

**Estudiante:** Oscar Ivan Salinas Perez.

## Acceso a la entrega

**El codigo completo esta en la rama [actividad-4-polimorfismo](https://github.com/RakzoNavi/InventarioPOO/tree/actividad-4-polimorfismo).** Esta rama `main` contiene la presentacion del proyecto.

- [Abrir el proyecto y su documentacion](https://github.com/RakzoNavi/InventarioPOO/tree/actividad-4-polimorfismo)
- [Leer las instrucciones completas](https://github.com/RakzoNavi/InventarioPOO/blob/actividad-4-polimorfismo/README.md)
- [Consultar el diagrama de clases](https://github.com/RakzoNavi/InventarioPOO/blob/actividad-4-polimorfismo/docs/diagrama-clases.md)
- [Ver los resultados de las pruebas](https://github.com/RakzoNavi/InventarioPOO/blob/actividad-4-polimorfismo/docs/resultado-pruebas.txt)
- [Descargar el proyecto de la actividad en ZIP](https://github.com/RakzoNavi/InventarioPOO/archive/refs/heads/actividad-4-polimorfismo.zip)

## Objetivo

Aplicar polimorfismo, herencia, una clase abstracta y una interfaz para administrar distintos tipos de productos mediante operaciones comunes.

## Funciones

- Registrar productos electronicos, alimentos y ropa.
- Listar, buscar y eliminar productos.
- Registrar entradas y salidas de existencias.
- Evitar codigos duplicados y salidas superiores al stock.
- Calcular el valor por producto y el valor total del inventario.
- Demostrar el comportamiento especifico de cada tipo de producto.

## Estructura del sistema

| Componente | Funcion |
| --- | --- |
| `Producto` | Clase abstracta con el estado encapsulado y las operaciones comunes. |
| `Valorable` | Interfaz que declara el calculo del valor de inventario. |
| `Electronico` | Producto con marca y meses de garantia. |
| `Alimento` | Producto con fecha de caducidad. |
| `Ropa` | Producto con talla y material. |
| `Inventario` | Registro, consulta y valoracion de productos. |
| `Main` | Menu interactivo y demostracion automatica. |
| `PruebasInventario` | Comprobaciones automaticas del comportamiento. |

## Abrir en IntelliJ IDEA

1. Descarga el ZIP de la rama de la actividad y descomprimelo.
2. En IntelliJ IDEA, selecciona **File > Open** y abre la carpeta que contiene `src` e `InventarioPOO.iml`.
3. Selecciona un JDK 17 o superior en **File > Project Structure > Project**.
4. Ejecuta una de las configuraciones incluidas:

| Configuracion | Uso |
| --- | --- |
| `Inventario` | Usar el menu para administrar productos. |
| `Demostracion` | Observar el ejemplo automatico de polimorfismo. |
| `Pruebas` | Ejecutar las 29 comprobaciones automaticas. |

Para clonar la rama con su historial:

```bash
git clone --branch actividad-4-polimorfismo https://github.com/RakzoNavi/InventarioPOO.git
```

## Demostracion y pruebas

El ejemplo inicia con un valor de inventario de $3300.00. Despues de ingresar 5 bolsas de arroz y retirar 1 audifono, el valor cambia a $2950.00. Una salida superior a las existencias se rechaza.

La suite incluida contiene **29 pruebas**, ejecutadas correctamente con Java 17. Las evidencias y la salida de la demostracion estan en `docs` dentro de la rama de la actividad.

## Alcance

Aplicacion de consola, sin dependencias externas ni base de datos. Los cambios permanecen en memoria durante la ejecucion y se reinician al cerrar el programa.

El informe Word se entrega por separado e incluye el diagrama UML, la explicacion del codigo, los resultados de las pruebas y las referencias bibliograficas. La grabacion debe agregarse al informe antes de la entrega.
