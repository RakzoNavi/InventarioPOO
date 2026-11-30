# InventarioPOO

Actividad formativa 4 de Programacion Orientada a Objetos. Oscar Ivan Salinas Perez. Java 17 e IntelliJ IDEA, sin dependencias externas.

## Abrir en IntelliJ IDEA

1. Descomprime el proyecto en una carpeta propia.
2. Selecciona **File > Open** y abre la carpeta `InventarioPOO`.
3. En **File > Project Structure > Project**, selecciona un JDK 17 o superior. En este equipo esta instalado en `C:\Users\ozkar\.jdks\ms-17.0.20.1`. Si el IDE indica que falta el SDK llamado `17`, usa **Add SDK > JDK** y selecciona esa carpeta; despues asignalo al proyecto.
4. Espera a que termine la indexacion. `src` debe aparecer como Sources Root; si no, clic derecho en `src` > **Mark Directory as > Sources Root**.
5. Ejecuta la configuracion **Inventario** para usar el menu, **Demostracion** para el ejemplo automatico o **Pruebas** para verificar el programa. Tambien puedes abrir cada clase con `main` y pulsar el triangulo verde.

## Funciones

- Registrar electronicos, alimentos y ropa; buscar, listar y eliminar productos.
- Registrar entradas y salidas con validacion de stock y codigos unicos.
- Calcular valor por producto y total con BigDecimal.
- Mostrar detalles especificos mediante una lista de referencias Producto.

Los datos estan en memoria y se reinician al cerrar. No usa base de datos. El valor corresponde a precio unitario por existencias; no incluye impuestos ni descuentos. Un alimento se considera vencido a partir del dia posterior a su fecha de caducidad. Esa consulta no bloquea movimientos.

## Diseno y polimorfismo

`Producto` es abstracta e implementa `Valorable`. `Electronico`, `Alimento` y `Ropa` reutilizan el estado encapsulado y las operaciones comunes de Producto, y sobrescriben `obtenerTipo()` y `obtenerDetalles()`.

```java
for (Producto producto : inventario.listar()) {
    System.out.println(producto.obtenerTipo() + " -> " + producto.obtenerDetalles());
}
```

La JVM elige la implementacion segun el objeto real. No se necesitan `instanceof` ni conversiones en ese recorrido. `Inventario` tambien usa referencias `Valorable` para sumar los valores. No se confunde sobrescritura con sobrecarga: aqui las subclases conservan las firmas.

El diagrama editable en Mermaid esta en `docs/diagrama-clases.md`. El informe Word y el proyecto se entregan por separado. Las evidencias de consola estan en `docs/`.

## Compilacion alternativa con JDK

Desde la raiz del proyecto, en PowerShell, ajusta la ruta del JDK si es necesario:

```powershell
$jdkInventario = 'C:\Users\ozkar\.jdks\ms-17.0.20.1'
$fuentesInventario = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object FullName
New-Item -ItemType Directory -Force out | Out-Null
& "$jdkInventario\bin\javac.exe" -encoding UTF-8 --release 17 -d out $fuentesInventario
& "$jdkInventario\bin\java.exe" '-Dfile.encoding=UTF-8' -cp out mx.ucnl.inventario.Main --demo
& "$jdkInventario\bin\java.exe" '-Dfile.encoding=UTF-8' -cp out mx.ucnl.inventario.PruebasInventario
```

## Grabacion sugerida de 4 a 6 minutos

1. Presentacion: nombre, materia, objetivo y tres tipos de producto.
2. Mostrar el diagrama; explicar herencia, abstraccion e interfaz.
3. Mostrar Producto y las sobrescrituras con `@Override`.
4. Ejecutar Demostracion; senalar que la misma llamada produce detalles distintos. El total inicial es 4 x 500 + 10 x 30 + 5 x 200 = $3300.00.
5. Explicar los movimientos: 3 x 500 + 15 x 30 + 5 x 200 = $2950.00; mostrar el rechazo de una salida de 999 unidades.
6. Ejecutar Pruebas y mostrar su resultado. En Inventario, registrar un producto y consultar sus detalles con la opcion 7.
7. Mostrar la rama, commit y archivos en GitHub. Cerrar con lo aprendido sobre despacho dinamico.

Despues de grabar y subir el video, copia su enlace al apartado correspondiente del informe. Verifica que el docente pueda abrirlo.

## GitHub

Repositorio: https://github.com/RakzoNavi/InventarioPOO. Rama de entrega: `actividad-4-polimorfismo`.

Para obtener el proyecto con su historial desde una terminal con acceso a GitHub:

```powershell
git clone https://github.com/RakzoNavi/InventarioPOO.git
cd InventarioPOO
git switch actividad-4-polimorfismo
```

Despues de modificarlo, para registrar y publicar tus propios cambios:

```powershell
git add .
git commit -m "Actualizar sistema de inventarios"
git push -u origin actividad-4-polimorfismo
```

El estado verificado de la entrega se documenta en el informe. La carpeta descomprimida del ZIP no incluye el directorio interno de Git; usa el clon para trabajar con el historial remoto.

## Referencias

- Oracle. (s. f.). *Abstract methods and classes*. https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html
- Oracle. (s. f.). *Polymorphism*. https://docs.oracle.com/javase/tutorial/java/IandI/polymorphism.html
- Oracle. (s. f.). *Interfaces*. https://docs.oracle.com/javase/tutorial/java/IandI/createinterface.html
- JetBrains. (s. f.). *Create your first Java application*. https://www.jetbrains.com/help/idea/creating-and-running-your-first-java-application.html
- GitHub. (s. f.). *About Git*. https://docs.github.com/en/get-started/using-git/about-git

Las paginas de Oracle citadas pertenecen a los tutoriales de JDK 8. Se emplean solo para los conceptos de abstraccion, interfaces y polimorfismo, comprobados tambien al compilar este proyecto con Java 17. El ejemplo actual de JetBrains utiliza Java 25; este proyecto utiliza clases convencionales compatibles con Java 17.
