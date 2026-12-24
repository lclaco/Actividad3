# Actividad3
## Venta de entradas 
### 02-04-2022
Genere el código de una aplicacion  de consola para venta de entradas a un evento, considerando que todos los asientos son iguales y que tienen el mismo valor. Se debe considerar que la capacidad del evento es para 30 espectadores. Se debe mostrar en la aplicación la cantidad de entradas vendidas, las entradas disponibles y la cantidad recaudada.
# Actividad4
## Mejorar proyecto 3
### 12-04-2022
Genere el código de una aplicacion  de consola para venta de entradas a un evento, considerando que existen 3 tipos de asientos con distinto valor:
-	Palco - $100.000.-
-	Platea - $60.000.-
-	Galería $30.000.-

Se debe considerar que la capacidad del evento es para 100 espectadores. Se debe mostrar en la aplicación la cantidad de entradas vendidas, las entradas disponibles y la cantidad recaudada.

## Ejecución (JDK 11 o superior)

Desde la raíz: `javac -encoding UTF-8 -d build evento/src/evento/Asiento.java evento/src/evento/AppVentaEntrada.java` y `java -cp build evento.AppVentaEntrada`.

El aforo de la implementación actual es 11 × 9 = 99 ubicaciones. No se cuentan encabezados de fila/columna. Los tests JUnit 5 comprueban límites, tarifas e intentos de doble venta; para ejecutarlos se requiere JUnit Jupiter.

Prueba de regresión sin dependencias, después de compilar las clases indicadas: `javac -encoding UTF-8 -cp build -d build tests/Smoke.java && java -cp build Smoke`.
