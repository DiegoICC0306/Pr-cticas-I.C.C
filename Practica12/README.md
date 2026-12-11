# Práctica 12: Herencia, Polimorfismo, Clases Abstractas e Interfaces
**Introducción a las Ciencias de la Computación (Semestre 2027-1)**  
**Facultad de Ciencias, UNAM**

---

## Datos de entrega

> **Nota:** Esta práctica se puede trabajar en parejas o de manera individual. Si trabajas en pareja, registra también los datos de tu compañero(a) y recuerda que ambos deben subir su archivo `.zip` indicando el nombre de su compañero(a) en `@author` y en este archivo.

- **Nombre completo:** Diego Emiliano Sánchez Chávez
- **Número de cuenta:** 324134195
- **Correo institucional:** diegosch0306@ciencias.unam.mx
- **Compañero(a) de equipo (si trabajaste en pareja):** Trabajo Individual.
---

## Comandos para compilar, ejecutar y documentar

Ejecuta los siguientes comandos desde la terminal ubicado en la raíz de esta carpeta (`practica12/`):

### 1. Compilación
```bash
javac -d bin src/*.java
```

### 2. Ejecución de pruebas (`PruebaMensajeria`)
```bash
java -cp bin PruebaMensajeria
```

### 3. Generación de documentación Javadoc
*(Asegúrate de haber agregado comentarios Javadoc con `@param`, `@return` y `@author` antes de ejecutar el comando.)*
```bash
javadoc -d doc -author -version src/*.java
```

---

## Evidencia de ejecución

Pega aquí la salida completa de `PruebaMensajeria` en terminal mostrando todas las verificaciones en `[OK]`:

```text
================================================================================
  ICC 2027-1 | VERIFICACION DE PRUEBAS: MENSAJERIA Y FLOTA (PRACTICA 12)
================================================================================

>>> 1.A PROBANDO CLASE BASE ENVIO:
[OK]    [1.1a] Normalizacion de pesoKg (1.0) y tarifaBase (0.0)
[OK]    [1.2a] Costo base tras normalizar == 12.0
[OK]    [1.2b] Costo base normal (2.5 kg, $30.0) == 60.0
[OK]    [1.1b] Estado inicial pendiente (entregado == false)
[OK]    [1.1c] Primera llamada a marcarEntregado() devuelve true
[OK]    [1.1d] Segunda llamada consecutiva a marcarEntregado() devuelve false
[OK]    [1.1e] toString() incluye el codigo ENV-01

>>> 1.B PROBANDO SUBCLASE ENVIOORDINARIO:
[OK]    [1.3a] Entrega en sucursal aplica 15% de descuento (85.0)
[OK]    [1.3b] diasEstimados <= 0 se ajusta a 1
[OK]    [1.3c] Entrega a domicilio conserva costo completo (100.0)
[OK]    [1.3d] toString() antepone [Ordinario]

>>> 1.C PROBANDO SUBCLASE ENVIOEXPRESS:
[OK]    [1.4a] Express sin seguro (5 kg, tarifa 40) == 150.0
[OK]    [1.4b] Paquete de 5 kg permite activar seguro (180.0)
[OK]    [1.4c] Seguro puede desactivarse regresando a 150.0
[OK]    [1.4d] Paquete > 25 kg rechaza seguro (false) y conserva costo 450.0
[OK]    [1.4e] toString() antepone [Express]

>>> 2. PROBANDO CENTROMENSAJERIA (POLIMORFISMO POR HERENCIA):
[OK]    [2.1] Total inicial del corte (ignorando null) == 685.0
[OK]    [2.2a] asegurarExpressPendientes() solo logra asegurar 1 envio (x1)
[OK]    [2.2b] Nuevo total del corte tras asegurar x1 == 715.0
[OK]    [2.2c] EnvioExpress ya entregado no se asegura automaticamente (0)

>>> 3. PROBANDO CLASE ABSTRACTA UNIDADREPARTO Y FLOTA:
[OK]    [3.1a] CamionetaReparto 20.0 km == 200.0 y km <= 0 == 0.0
[OK]    [3.1b] MotoReparto valida cilindrada minima (>= 50 -> 125)
[OK]    [3.1c] MotoReparto 10.0 km == 35.0 y 20.0 km (con bono) == 95.0
[OK]    [3.2] Gasto total de flota en 20.0 km (ignorando null) == 295.0

>>> 4.1 PROBANDO INTERFAZ IMPRIMIBLE EN CENTROMENSAJERIA:
Sucursal: Sucursal Norte
[OK]    [4.1a] imprimirFichas() imprime y cuenta los 4 elementos no nulos
[OK]    [4.1b] Fichas generadas por Envio y MotoReparto son validas

>>> PRUEBAS PROPIAS (1.5 EnvioInternacional, 2.2 y 4.2 Asegurable):
  [Pendiente] Agrega aqui tus verificaciones usando verificar(...).
[OK]    [1.5a] El costo de EnvioInternacional es 240.0 para 10 kg y tarifa 20.0
[OK]    [1.5b] El costo de EnvioInternacional aumenta si es un producto frágil
[OK]    [2.2a] Se ignora null y el total de los envios es de 485.0
[OK]    [4.2a] El monto de cobertura de EnvioInternacional es 10000.0 si es frágil
[OK]    [4.2b] El monto de cobertura de CamionetaReparto es de 120000.0

================================================================================
  RESUMEN FINAL: 31 de 31 pruebas exitosas.
================================================================================

```

---

## Consideraciones de diseño y análisis de pruebas

### Parte 1.2 (`Envio` --- `probarEnvio`)
- **a)** ¿En qué línea(s) de `probarEnvio()` se invoca por segunda vez `marcarEntregado()` sobre un mismo envío?
  > Línea 66.
- **b)** ¿Por qué debe verificarse que esa segunda llamada devuelva `false`?
  > Porque primero no estaba activado, y la primera llamada lo activa, así que a la siguiente llamada retorna false porque no se puede activar si ya esta activado.

### Parte 1.3 (`EnvioOrdinario` --- `probarEnvioOrdinario`)
Un compañero propone evitar la llamada a `super` escribiendo `return getTarifaBase() * 0.85;` cuando se entregue en sucursal:
- **a)** ¿Qué valor exacto devolvería esa propuesta para `e1` en lugar de `85.0`?
  > 34
- **b)** ¿En qué línea(s) de `probarEnvioOrdinario()` se detectaría el fallo?
  > Línea 86
- **c)** Considerando las validaciones de `Envio`, ¿podría existir algún envío válido donde esa fórmula errónea coincida con el costo real? Justifica brevemente.
  > No, porque para coincidir el pesoKg tendría que valer 0.0, pero Envio pide pesos mayores a 0.

### Parte 1.4 (`EnvioExpress` --- `probarEnvioExpress`)
- **a)** ¿En qué línea(s) de `probarEnvioExpress()` se intenta asegurar el paquete que rebasa los `25.0 kg`?
  > Línea 114.
- **b)** ¿Por qué conviene verificar tanto el retorno booleano de `activarSeguroFragil(true)` como que `calcularCosto()` permanezca sin cargo extra?
  > [Escribe aquí tu respuesta]

### Parte 1.5 (`EnvioInternacional` --- Consideraciones de diseño)
Explica tus decisiones para modelar los paquetes internacionales: ¿utilizaste herencia (y respecto a qué clase) o no, y por qué?, ¿qué datos adicionales incluiste y qué reglas particulares definiste para considerar válido el estado de un objeto?
> [Escribe aquí tu explicación]

### Parte 2.2 (`CentroMensajeria` --- `probarCentroMensajeria`)
Supón que en `asegurarExpressPendientes()` alguien convierte directamente cada elemento no nulo con `(EnvioExpress) envios[i]` sin verificar antes su tipo:
- **a)** ¿Ese cambio provocaría un error de compilación o de ejecución al correr `probarCentroMensajeria()`?
  > [Escribe aquí tu respuesta]
- **b)** ¿En qué elemento del arreglo de prueba fallaría?
  > [Escribe aquí tu respuesta]
- **c)** ¿Por qué en `calcularTotalEnvios()` no se necesita usar `instanceof` ni hacer una conversión (*cast*)?
  > [Escribe aquí tu respuesta]

### Parte 3.3 (`UnidadReparto` --- Experimento de error con clase abstracta)
- **a)** ¿Por qué conviene declarar `UnidadReparto` como `abstract` y qué implicaría en el dominio si se dejara como una clase concreta?
  > [Escribe aquí tu respuesta]
- **b)** Reporte del experimento intentando crear directamente `new UnidadReparto(...)` en `PruebaMensajeria.java` *(recuerda dejar comentada la instrucción en el código antes de entregar)*:
  - **Tipo de error:** [Compilación / Ejecución]
  - **Código propuesto:**
    ```java
    // [Pega aquí la instrucción que probaste]
    ```
  - **Mensaje mostrado en consola:**
    ```text
    [Pega aquí el mensaje de error completo]
    ```

### Parte 4.1 (`Imprimible` --- `probarImprimibles`)
- **a)** ¿Qué tipos de objetos del sistema se pueden agregar en un arreglo de tipo `Imprimible[]`?
  > [Escribe aquí tu respuesta]
- **b)** ¿En qué método y línea(s) de `PruebaMensajeria.java` se prueba esto?
  > [Escribe aquí tu respuesta]
- **c)** Si dentro de `imprimirFichas(Imprimible[] elementos)` alguien escribiera `elementos[i].calcularCosto()` argumentando que en el arreglo hay envíos, ¿qué ocurriría al compilar y por qué?
  > [Escribe aquí tu respuesta]

---

## Comentarios adicionales

Agrega aquí cualquier observación sobre el desarrollo de la práctica (decisiones de diseño en `EnvioInternacional` o `Asegurable`, dificultades encontradas, etc.).
> [Escribe aquí tus comentarios]
