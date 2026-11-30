# InventarioPOO

Actividad formativa 4 de Programaci�n Orientada a Objetos. Oscar Ivan Salinas Perez. Java 17 e IntelliJ IDEA, sin dependencias externas.

## Abrir en IntelliJ IDEA

1. Descomprime el proyecto en una carpeta propia.
2. Selecciona **File > Open** y abre la carpeta `InventarioPOO`.
3. En **File > Project Structure > Project**, selecciona un JDK 17 o superior. En este equipo est� instalado en `C:\Users\ozkar\.jdks\ms-17.0.20.1`. Si el IDE indica que falta el SDK llamado `17`, usa **Add SDK > JDK** y selecciona esa carpeta; despu�s as�gnalo al proyecto.
4. Espera a que termine la indexaci�n. `src` debe aparecer como Sources Root; si no, clic derecho en `src` > **Mark Directory as > Sources Root**.
5. Ejecuta la configuraci�n **Inventario** para usar el men�, **Demostracion** para el ejemplo autom�tico o **Pruebas** para verificar el programa. Tambi�n puedes abrir cada clase con `main` y pulsar el tri�ngulo verde.

## Funciones

- Registrar electr�nicos, alimentos y ropa; buscar, listar y eliminar productos.
- Registrar entradas y salidas con validaci�n de stock y c�digos �nicos.
- Calcular valor por producto y total con BigDecimal.
- Mostrar detalles espec�ficos mediante una lista de referencias Producto.

Los datos est�n en memoria y se reinician al cerrar. No usa base de datos. El valor corresponde a precio unitario por existencias; no incluye impuestos ni descuentos. Un alimento se considera vencido a partir del d�a posterior a su fecha de caducidad. Esa consulta no bloquea movimientos.

## Dise�o y polimorfismo

`Producto` es abstracta e implementa `Valorable`. `Electronico`, `Alimento` y `Ropa` heredan sus atributos privados y operaciones comunes, y sobrescriben `obtenerTipo()` y `obtenerDetalles()`.

```java
for (Producto producto : inventario.listar()) {
    System.out.println(producto.obtenerTipo() + " -> " + producto.obtenerDetalles());
}
```

La JVM elige la implementaci�n seg�n el objeto real. No se necesitan `instanceof` ni conversiones en ese recorrido. `Inventario` tambi�n usa referencias `Valorable` para sumar los valores. No se confunde sobrescritura con sobrecarga: aqu� las subclases conservan las firmas.

El diagrama editable en Mermaid est� en `docs/diagrama-clases.md`. El informe Word y el proyecto se entregan por separado. Las evidencias de consola est�n en `docs/`.

## Compilaci�n alternativa con JDK

Desde la ra�z del proyecto, en PowerShell, ajusta la ruta del JDK si es necesario:

```powershell
$jdkInventario = 'C:\Users\ozkar\.jdks\ms-17.0.20.1'
$fuentesInventario = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object FullName
New-Item -ItemType Directory -Force out | Out-Null
& "$jdkInventario\bin\javac.exe" -encoding UTF-8 --release 17 -d out $fuentesInventario
& "$jdkInventario\bin\java.exe" '-Dfile.encoding=UTF-8' -cp out mx.ucnl.inventario.Main --demo
& "$jdkInventario\bin\java.exe" '-Dfile.encoding=UTF-8' -cp out mx.ucnl.inventario.PruebasInventario
```

## Grabaci�n sugerida de 4 a 6 minutos

1. Presentaci�n: nombre, materia, objetivo y tres tipos de producto.
2. Mostrar el diagrama; explicar herencia, abstracci�n e interfaz.
3. Mostrar Producto y las sobrescrituras con `@Override`.
4. Ejecutar Demostracion; se�alar que la misma llamada produce detalles distintos. El total inicial es 4 � 500 + 10 � 30 + 5 � 200 = $3300.00.
5. Explicar los movimientos: 3 � 500 + 15 � 30 + 5 � 200 = $2950.00; mostrar el rechazo de una salida de 999 unidades.
6. Ejecutar Pruebas y mostrar su resultado. En Inventario, registrar un producto y consultar sus detalles con la opci�n 7.
7. Mostrar la rama, commit y archivos en GitHub. Cerrar con lo aprendido sobre despacho din�mico.

Despu�s de grabar y subir el video, copia su enlace al apartado correspondiente del informe. Verifica que el docente pueda abrirlo.

## GitHub

Repositorio: https://github.com/RakzoNavi/InventarioPOO. Rama de entrega: `actividad-4-polimorfismo`.

Para obtener el proyecto con su historial desde una terminal con acceso a GitHub:

```powershell
git clone https://github.com/RakzoNavi/InventarioPOO.git
cd InventarioPOO
git switch actividad-4-polimorfismo
```

Despu�s de modificarlo, para registrar y publicar tus propios cambios:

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

Las p�ginas de Oracle citadas pertenecen a los tutoriales de JDK 8. Se emplean solo para los conceptos de abstracci�n, interfaces y polimorfismo, comprobados tambi�n al compilar este proyecto con Java 17. El ejemplo actual de JetBrains utiliza Java 25; este proyecto utiliza clases convencionales compatibles con Java 17.
