# Práctica 11: Arreglos de Objetos, Matrices y Datos por Consola (`CentroDistribucion`)
**Introducción a las Ciencias de la Computación (Semestre 2027-1)**  
**Facultad de Ciencias, UNAM**

--- //voy voy voy aun no acabo

## Datos del alumno

> **Nota de privacidad:** Si publicas tu proyecto en un repositorio público de GitHub, **no es necesario que incluyas esta sección** en este archivo para proteger tu privacidad. Es suficiente con que tus datos completos estén registrados en la entrega directa de Google Classroom.

- **Nombre completo:** Diego Emiliano Sánchez Chávez / Lopez Perez Luis Angel
- **Número de cuenta:** 324134195 / 324243174


---

## Descripción de la práctica

Breve descripción de tu diseño de clases y de las pruebas implementadas.
> La práctica consistió en completar los archivos proporcionados para un centro de distribución. La mayor parte del diseño de clases se baso en usar ciclos fors para recorrer los arreglos y buscar/modificar cosas dentro de ellos. Primero, desarrollamos métodos estáticos que servían para analizar datos de la carga, como calcular promedios, el total de un arreglo, buscar el dato mayor de un arreglo, etc. EL ayudante de laboratorio nos ayudo con la mayoría de estos. Luego, desarrollamos los métodos de la clase RutaReparto, para los cuales elaboramos métodos para obtener datos, sumar la carga total de una semana, obtener el promedio diario de cargas, y también sobreescribimos el método toString para poder imprimir los dato de la Ruta. Luego, hicimos la implementación de la clase CentroDistribución, donde hicimos métodos getters para datos importantes, un método que busca el inidcador de la ruta de la clave que le metas, un método que suma el peso total en el día indicado, y otro que revisa las rutas y devuleve la que tenga la mayor carga. Luego, en la clase ReporteCentro hicimos uso de los args para poder recibir pesos que el usuario indique desde la terminal, y luego con otro método, hacer e imprimir el nombre del centro de distribución, la cantidad de días en las que hubo cargas, el total de peso de la semana, y el promedio. Después, realizamos el reto de haver un método que regresara un nuevo arreglo ordenado de mayor a menor, haciendo uso de un algoritmo de ordenamiento Bubble sort. Finalmente, nos encargamos de implementar las pruebas para todos los métodos, y asegurarnos que todo fuera funcional.

---

## Comandos para compilar, ejecutar y documentar

Ejecuta los siguientes comandos desde la terminal ubicado en la raíz de esta carpeta:

### 1. Compilación
```bash
javac -d bin src/*.java
```

### 2. Ejecución de pruebas (`PruebaDistribucion`) y programa por consola (`ReporteCentro`)
```bash
java -cp bin PruebaDistribucion 
java - cp bin ReporteCentro {Nombre, double, double, double, double, double}
```

### 3. Generación de documentación Javadoc
*(Asegúrate de haber creado los comentarios Javadoc con `@param` y `@return` de todos los constructores y métodos que implementaste antes de ejecutar el comando.)*
```bash
javadoc -d doc -author -version src/*.java
```

---

## Evidencia de ejecución

Copia y pega aquí la salida completa de `PruebaDistribucion` (incluyendo tus verificaciones en `[OK]` y tu prueba personalizada) y las ejecuciones de `ReporteCentro` (sin argumentos suficientes, con `Norte` y con `Centro Sur`):

```text
================================================================================
  ICC 2027-1 | VERIFICACION DE PRUEBAS: CENTRO DE DISTRIBUCION (PRACTICA 11)
================================================================================

>>> 1. PROBANDO ANALISIS TABULAR DE CARGAS (MATRIZ 2D):
[OK]    [1.1a] Promedio de Ruta-1 == 20.4 y Ruta-0 == 12.4
[OK]    [1.1b] Promedio ante null o vacio == 0.0
[OK]    [1.2]  Arreglo de promedios == {12.4, 20.4, 10.4}
[OK]    [1.3a] Total de Dia.MARTES == 39.0 y Dia.MIERCOLES == 47.5
[OK]    [1.3b] Total de día Null
[OK]    [1.3b] Total de matriz Null
[OK]    [1.4] Indice de ruta con mayor carga semanal == 1

>>> 2. PROBANDO RUTAREPARTO (OBJETO PARA UNA FILA):
[OK]    [2.1a] Clave y destino en ruta0
[OK]    [2.1b] Peso de Dia.LUNES
[OK]    [2.1b] Peso de Dia.MIERCOLES
[OK]    [2.1b] Peso de Dia NULL
[OK]    [2.2a] Carga total semanal
[OK]    [2.2b] Promedio diario
[OK]    [2.3] toString de ruta0

>>> 3. PROBANDO CENTRODISTRIBUCION (TRANSFORMANDO TABLAS A OBJETOS):
[OK]    [2.4a] Cantidad == 3 y destino[1] == Guadalajara
[OK]    [2.4b] Obtener la RutaReparto con indice fuera de rango (10 o -1) devuelve null.
[OK]    [2.5]  Buscar Ruta-1 == 1 y Ruta-9 == -1
[OK]    [2.6a] Total del centro para Dia.MARTES == 39.0 y Dia.MIERCOLES == 47.5
[OK]    [2.6b] La ruta con mayor carga semanal es Ruta-1

>>> 4. PROBANDO RETO (COPIA Y ORDENAMIENTO POR CARGA SEMANAL):
[OK]    [4.1a] Copia ordenada:Ruta-1, Ruta-0, Ruta-2
[OK]    [4.1b] Arreglo original intacto: Ruta-0, Ruta-1, Ruta-2

================================================================================
  RESUMEN FINAL: 21 de 21 pruebas exitosas.
================================================================================
Resumen de prueba personalizada:
 Nombre: Sánchez
 Cantidad de rutas: 2
 Ruta 01: R-01, destino: CDMX, total carga: 196.2
 Ruta 02: R-02, destino: Barcelona, total carga: 97.9
 Ruta de R-01: 0
 Ruta de R-02: 1
 Total de un Viernes: 35.5
Rutas ordenadas por carga : 
Elemento del indice 0 : R-01, destino: CDMX, total carga: 196.2
Elemento del indice 1 : R-02, destino: Barcelona, total carga: 97.9

```

---

## Preguntas de reflexión

1. **En la Parte 1 (`AnalisisCarga`), el cálculo de promedios por ruta pudo apoyarse directamente en un método diseñado para arreglos unidimensionales (`double[]`), mientras que la suma de un día específico necesitó un ciclo explícito recorriendo ruta por ruta. Explica por qué ocurre esta diferencia según la forma en que Java representa una matriz (`double[][]`).**
   > Porque Java los entiende como un arreglo de arreglos, no puede simplemente buscar algún dato como si fuera una tabla, es necesario hacer un ciclo que recorra primero el arreglo, y luego dentro del arreglo, recorra los datos para obtener el que se busca.

2. **En la Parte 2.5 (`CentroDistribucion`), ¿tu implementación considera `"Ruta-0"` como algo diferente a `"ruta-0"`? Justifica qué ocurre con tu código en ese caso y qué pasaría si compararas cadenas usando `==` en lugar del método adecuado de `String`.**
   > No, ya que usamos el método IgnoreCase el cuál ignora lás mayusculas y solo busca si esta escrito igual o no. Si comparamos cadenas con == solo estamos comparando la dirección en memoria, porque String no es un tipo primitivo como char.

3. **Al ejecutar `ReporteCentro` desde la terminal con los datos de `Norte` y de `Centro Sur`, ¿qué efecto tiene escribir comillas alrededor de `"Centro Sur"` sobre el arreglo `String[] args` que recibe `main`, y por qué en `ReporteCentro` basta revisar `args.length` sin necesidad de verificar `args == null`?**
   > las "" hacen que la terminal agrupe centro sur como el unico argumento en arg[0]
   >en lugar de dividirlo por eso el espacio en los  lelementos separados
   >de modo que basto revisar con args.length.
   > 

4. **En `RutaReparto` y `CentroDistribucion` cada objeto guarda su propia información en atributos, pero ¿consideraste necesario definir atributos o crear instancias con `new` para usar `AnalisisCarga`? Explica cómo decidiste diseñar e invocar sus métodos y por qué.**
   > No fue necesario definir atributos ni crear instancias con new para utilizar AnalisisCarga ya que funciona como una clase de utilidad cuya unica responsabilidad esta en realizar las operaciones con los arreglos.

   >A diferencia de RutaReparto y CentroDistribucion que modelan entidades con datos propios que persisten en cada objeto, AnalisisCarga no necesita almacenar informacion entre cada llamada por eso de le puso static.

---

## Comentarios adicionales sobre tu experiencia

Agrega aquí cualquier observación pertinente sobre el desarrollo de la práctica (por ejemplo: qué decisiones tomaste al diseñar tus métodos, qué partes te costaron más trabajo o dónde te atoraste).

> Durante el desarrollo de la práctica decidimos diseñar AnalisisCarga con métodos estáticos para reutilizar sus cálculos directamente en RutaReparto y ReporteCentro sin duplicar código. Las partes que más trabajo nos costaron fueron implementar el ordenamiento de burbuja en cargaOrdenada() sin alterar el arreglo original de rutas, manejar correctamente los índices y valores null en los arreglos, y depurar la estructura de llaves entre las distintas clases.
