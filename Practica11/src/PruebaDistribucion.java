/**
 * Pruebas para las clases: Dia, AnalisisCarga, RutaReparto y
 * CentroDistribucion. 
 *
 * @author Diego Emiliano Sánchrez Chávez / Lopez Perez Luis Angel
 * @version 1.0
 */
public class PruebaDistribucion {

    
    private static int pruebasExitosas = 0;
    private static int totalPruebas = 0;

    /**
     * Ejecuta las verificaciones de las Partes 1, 2 , 4, y la prueba personalizada.
     *
     * @param args Argumentos de linea de comandos.
     */
    public static void main(String[] args) {
        /* 
         * Completa cada bloque usando el metodo auxiliar verificar(...)
         *  conforme avances en la implementacion de cada inciso.
        */
        System.out.println("================================================================================");
        System.out.println("  ICC 2027-1 | VERIFICACION DE PRUEBAS: CENTRO DE DISTRIBUCION (PRACTICA 11)");
        System.out.println("================================================================================\n");

        // ---------------------------------------------------------------------
        // PARTE 1: ANALISIS TABULAR DE CARGAS (MATRIZ 2D Y ENUM DIA)
        // ---------------------------------------------------------------------
        System.out.println(">>> 1. PROBANDO ANALISIS TABULAR DE CARGAS (MATRIZ 2D):");
        double[][] cargas = {
            { 10.5, 12.0, 14.5, 11.5, 13.5 }, // Ruta-0: Suma = 62.0, Prom = 12.4
            { 20.5, 18.0, 22.5, 19.5, 21.5 }, // Ruta-1: Suma = 102.0, Prom = 20.4
            {  8.5,  9.0, 10.5, 11.5, 12.5 }  // Ruta-2: Suma = 52.0, Prom = 10.4
        };

        // Ejemplo de prueba para Parte 1:
        // double promR1 = ...; // Invoca aqui tu metodo de 1.1 con cargas[1]
        // verificar("[1.1a] Promedio de Ruta-1 == 20.4", Math.abs(promR1 - 20.4) < 1e-9, "Obtenido: " + promR1);
    
        // POR HACER — Implementa y verifica cada caso conforme resuelves los incisos:
        // [1.1a] Promedio de cargas[1] (Ruta-1) == 20.4 y cargas[0] (Ruta-0) == 12.4.
        double promR1 = AnalisisCarga.promedio(cargas[1]);
        double promR0 = AnalisisCarga.promedio(cargas[0]);
        verificar("[1.1a] Promedio de Ruta-1 == 20.4 y Ruta-0 == 12.4",
                Math.abs(promR1 - 20.4) < 1e-9 && Math.abs(promR0 - 12.4) < 1e-9,
                "Obtenido R1: " + promR1 + ", R0: " + promR0);
        // [1.1b] Promedio ante null o arreglo vacio == 0.0.
        double promNull = AnalisisCarga.promedio(null);
        double promVacio = AnalisisCarga.promedio(new double[0]);
        verificar("[1.1b] Promedio ante null o vacio == 0.0",
        Math.abs(promNull - 0.0) < 1e-9 && Math.abs(promVacio - 0.0) < 1e-9,
        "Obtenido null: " + promNull + ", vacio: " + promVacio);
        // [1.2]  Arreglo de promedios por fila == { 12.4, 20.4, 10.4 }.
        double[] proms = AnalisisCarga.promediosPorFila(cargas);
        boolean okProms = proms.length == 3
        && Math.abs(proms[0] - 12.4) < 1e-9
        && Math.abs(proms[1] - 20.4) < 1e-9
        && Math.abs(proms[2] - 10.4) < 1e-9; 
        verificar("[1.2]  Arreglo de promedios == {12.4, 20.4, 10.4}", okProms, "");
        // [1.3a] Total de Dia.MARTES == 39.0 y Dia.MIERCOLES == 47.5.
        double totalMartes = AnalisisCarga.totalDia(cargas, Dia.MARTES);
        double totalMiercoles = AnalisisCarga.totalDia(cargas, Dia.MIERCOLES);
        verificar("[1.3a] Total de Dia.MARTES == 39.0 y Dia.MIERCOLES == 47.5", 
            Math.abs(totalMartes - 39.0) < 1e-9 && Math.abs(totalMiercoles - 47.5) < 1e-9,
             "Obtenido Martes: " + totalMartes + ", Miercoles: " + totalMiercoles);
        
        
        // [1.3b] Total del dia ante dia null o matriz null == 0.0.
        double totalNull = AnalisisCarga.totalDia(cargas, null);
        verificar("[1.3b] Total de día Null", Math.abs(totalNull - 0.0) < 1e-9, "");
        double matrizNull = AnalisisCarga.totalDia(null, Dia.LUNES);
        verificar("[1.3b] Total de matriz Null", Math.abs(matrizNull - 0.0) < 1e-9, "");
        // [1.4]  Indice de ruta con mayor carga semanal == 1 (y -1 si null).
        int indiceMayor = AnalisisCarga.rutaMayorCarga(cargas);
        int indiceNull = AnalisisCarga.rutaMayorCarga(null);
        verificar("[1.4] Indice de ruta con mayor carga semanal == 1", 
            indiceMayor == 1 && indiceNull == -1, "Obtenido mayor: " + indiceMayor + ", null: " + indiceNull);
         
        // ---------------------------------------------------------------------
        // PARTE 2.A: RUTAREPARTO (OBJETO PARA UNA FILA)
        // ---------------------------------------------------------------------
        System.out.println("\n>>> 2. PROBANDO RUTAREPARTO (OBJETO PARA UNA FILA):");

        // Ejemplo de prueba para Parte 2.A:
        // RutaReparto ruta0 = new RutaReparto("Ruta-0", "Monterrey", cargas[0]);
        // verificar("[2.1a] Clave y destino en ruta0",
        //           "Ruta-0".equals(ruta0.tuGetterClave()) && "Monterrey".equals(ruta0.tuGetterDestino()), "");

        // POR HACER — Crea ruta0 = new RutaReparto("Ruta-0", "Monterrey", cargas[0]) y verifica:
        RutaReparto ruta0 = new RutaReparto("Ruta-0", "Monterrey", cargas[0]);
        // [2.1a] Clave == "Ruta-0" y destino == "Monterrey".
        verificar("[2.1a] Clave y destino en ruta0", "Ruta-0".equals(ruta0.getClave()) && "Monterrey".equals(ruta0.getDestino()), "");
        // [2.1b] Peso de Dia.LUNES == 10.5, Dia.MIERCOLES == 14.5 y null == 0.0.
        verificar("[2.1b] Peso de Dia.LUNES", ruta0.getPesoRegistrado(Dia.LUNES)==10.5, "");
        verificar("[2.1b] Peso de Dia.MIERCOLES", ruta0.getPesoRegistrado(Dia.MIERCOLES)==14.5, "");
        verificar("[2.1b] Peso de Dia NULL", ruta0.getPesoRegistrado(null)==0.0, "");
        // [2.2a] Carga total semanal de ruta0 == 62.0.
        verificar("[2.2a] Carga total semanal", ruta0.cargaTotal()==62.0, "");
        // [2.2b] Promedio diario de ruta0 == 12.4.
        verificar("[2.2b] Promedio diario", ruta0.promedioDiario() == 12.4, "");
        // [2.3]  toString() de ruta0 contiene "Ruta-0", "Monterrey" y "62.0".
        verificar("[2.3] toString de ruta0", ruta0.toString().contains("Ruta-0") && ruta0.toString().contains("Monterrey") && ruta0.toString().contains("62.0"), "");
        // ---------------------------------------------------------------------
        // PARTE 2.B: CENTRODISTRIBUCION (TRANSFORMANDO TABLAS A OBJETOS)
        // ---------------------------------------------------------------------
        System.out.println("\n>>> 3. PROBANDO CENTRODISTRIBUCION (TRANSFORMANDO TABLAS A OBJETOS):");
        String[] claves = { "Ruta-0", "Ruta-1", "Ruta-2" };
        String[] destinos = { "Monterrey", "Guadalajara", "Oaxaca" };

        // Ejemplo de prueba para Parte 2.B:
        // CentroDistribucion centro = new CentroDistribucion("Centro Sur", claves, destinos, cargas);
        // verificar("[2.4a] Cantidad == 3 y destino[1] == Guadalajara",
        //           centro.tuCantidad() == 3 && "Guadalajara".equals(centro.tuObtenerRuta(1).tuGetterDestino()), "");

        // POR HACER — Crea centro = new CentroDistribucion("Centro Sur", claves, destinos, cargas) y verifica:
        CentroDistribucion centro = new CentroDistribucion("Centro Sur", claves, destinos, cargas);
        // [2.4a] Cantidad de rutas == 3; obtener la RutaReparto del indice 1 tiene destino "Guadalajara".
        verificar("[2.4a] Cantidad == 3 y destino[1] == Guadalajara", centro.cantidadRutas() == 3 
                    && "Guadalajara".equals(centro.getRutas(1).getDestino()), "");
        // [2.4b] Obtener la RutaReparto con indice fuera de rango (10 o -1) devuelve null.
        verificar("[2.4b] Obtener la RutaReparto con indice fuera de rango (10 o -1) devuelve null.",
                centro.getRutas(10) == null && centro.getRutas(-1) == null, "");
        // [2.5]  Buscar "Ruta-1" devuelve indice 1; buscar "Ruta-9" devuelve -1.
        verificar("[2.5]  Buscar Ruta-1 == 1 y Ruta-9 == -1",
        centro.buscarRuta("Ruta-1") == 1 && centro.buscarRuta("Ruta-9") == -1, "");
        // [2.6a] Total del centro para Dia.MARTES == 39.0 y Dia.MIERCOLES == 47.5.
        verificar("[2.6a] Total del centro para Dia.MARTES == 39.0 y Dia.MIERCOLES == 47.5",
        Math.abs(centro.totalDia(Dia.MARTES)- 39.0) < 1e-9 
         && Math.abs(centro.totalDia(Dia.MIERCOLES)- 47.5) < 1e-9, "Obtenido Martes: "
         + centro.totalDia(Dia.MARTES) + ", Miercoles: " + centro.totalDia(Dia.MIERCOLES));
        // [2.6b] La ruta con mayor carga semanal es el objeto cuya clave es "Ruta-1".
        RutaReparto mayorCentro = centro.rutaMayorCarga();
        verificar("[2.6b] La ruta con mayor carga semanal es Ruta-1",
        mayorCentro != null && "Ruta-1".equals(mayorCentro.getClave()), "");
        // ---------------------------------------------------------------------
        // PARTE 4 (RETO): COPIA Y ORDENAMIENTO POR CARGA SEMANAL
        // ---------------------------------------------------------------------
        System.out.println("\n>>> 4. PROBANDO RETO (COPIA Y ORDENAMIENTO POR CARGA SEMANAL):");

        // POR HACER:
        RutaReparto[] ordenadas = centro.cargaOrdenada();
        // [4.1a] El arreglo devuelto tiene tamano 3 y queda ordenado: Ruta-1, Ruta-0, Ruta-2.
        boolean ordenOk = ordenadas != null && ordenadas.length == 3
        && "Ruta-1".equals(ordenadas[0].getClave())
        && "Ruta-0".equals(ordenadas[1].getClave())
        && "Ruta-2".equals(ordenadas[2].getClave());
        verificar("[4.1a] Copia ordenada:Ruta-1, Ruta-0, Ruta-2", ordenOk, "");
        // [4.1b] El arreglo interno del centro conserva su orden original: Ruta-0, Ruta-1, Ruta-2.
        boolean originalOk = "Ruta-0".equals(centro.getRutas(0).getClave())
        && "Ruta-1".equals(centro.getRutas(1).getClave())
        && "Ruta-2".equals(centro.getRutas(2).getClave());
verificar("[4.1b] Arreglo original intacto: Ruta-0, Ruta-1, Ruta-2", originalOk, "");
        // Nota:  Aunque aqui se prueba con 3 rutas, tu metodo debe funcionar para cualquier
        //        cantidad de elementos (evita casos fijos con if/else); prueba otros tamanos.

        System.out.println("\n================================================================================");
        System.out.println("  RESUMEN FINAL: " + pruebasExitosas + " de " + totalPruebas + " pruebas exitosas.");
        System.out.println("================================================================================");

        // ---------------------------------------------------------------------
        // PRUEBA PERSONALIZADA (Parte 5.2):
        // Crea un CentroDistribucion con tu primer apellido y al menos 2 rutas propias,
        String[] misClaves = {"R-01", "R-02"};
        String[] misDestinos = {"CDMX", "Barcelona"};
        double[][] misCargas = {{12.0, 40.7, 98.0, 15.5, 30.0}, {30.0, 20.9, 40.5, 1.0, 5.5}};
        CentroDistribucion pruebaPers = new CentroDistribucion("Sánchez", misClaves, misDestinos, misCargas); 
        System.out.println("Resumen de prueba personalizada:" + 
                            "\n Nombre: " + pruebaPers.getNombre() +
                            "\n Cantidad de rutas: " + pruebaPers.cantidadRutas() + 
                            "\n Ruta 01: "  + pruebaPers.getRutas(0) +
                            "\n Ruta 02: " + pruebaPers.getRutas(1) + 
                            "\n Ruta de R-01: " + pruebaPers.buscarRuta("R-01") + 
                            "\n Ruta de R-02: " + pruebaPers.buscarRuta("R-02") + 
                            "\n Total de un Viernes: " + pruebaPers.totalDia(Dia.VIERNES));
                            System.out.println("Rutas ordenadas por carga : ");
                            RutaReparto[] ordenado = pruebaPers.cargaOrdenada(); 

                            for (int i = 0; i < ordenado.length; i++) {
                            System.out.println("Elemento del indice " + i + " : " + ordenado[i]);
                            }

        

        // imprime su resumen, el total de un dia y las rutas ordenadas por carga.
        // ---------------------------------------------------------------------
    }

    /**
     * Registra y reporta en consola el resultado de una verificacion.
     *
     * @param descripcion Que comportamiento se esta evaluando.
     * @param condicion Resultado booleano esperado ({@code true} si pasa la prueba).
     * @param detalle Informacion diagnostica a mostrar solo si falla.
     */
    private static void verificar(String descripcion, boolean condicion, String detalle) {
        totalPruebas++;
        if (condicion) {
            pruebasExitosas++;
            System.out.println("[OK]    " + descripcion);
        } else {
            System.out.println("[FALLO] " + descripcion
                    + (detalle.isEmpty() ? "" : " -> " + detalle));
        }
    }
}
