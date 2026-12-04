/**
 * Administra un conjunto de rutas de reparto construidas a partir de arreglos
 * paralelos de claves y destinos junto con una matriz de cargas diarias.
 *
 * @author Diego Emiliano Sánchez Chávez / Lopez Perez Luis Angel
 * @version 2.0
 */
public class CentroDistribucion {

    // ATRIBUTOS
    // Declara aqui los atributos necesarios para representar 
    // al centro y sus rutas.

    private String nombre;
    private RutaReparto[] rutas;

    // CONSTRUCTORES Y METODOS
    // Requerimiento 2.4: 
    // Constructor que recibe el nombre del centro, el arreglo de claves,
    // el arreglo de destinos y la matriz de cargas, 
    // y construye cada ruta considerando los mismos indices; 
    // Agrega los metodos de consutla para los atributos de tu clase
    /**
     * Constructor para inicializar un centro de distribución con parámetros.
     * 
     * @param nombre Nombre del centro de distribución.
     * @param claves Arreglo con las claves de las rutas.
     * @param destinos Arreglo con los destinos de las rutas.
     * @param cargas Matriz con las cargas semanales por ruta.
     */
    public CentroDistribucion(String nombre, String[] claves, String[] destinos, double[][] cargas){
    this.nombre = nombre; 
    this.rutas = new RutaReparto[cargas.length];
    for (int i = 0; i < cargas.length; i++){
        this.rutas[i] = new RutaReparto(claves[i], destinos[i], cargas[i]);
    }
    } 

    /**
     * Método que devuelve la cantidad de rutas en el centro de distribución.
     * 
     * @return La cantidad de rutas.
     */ 
    public int cantidadRutas(){
        return this.rutas.length;
    }

    /**
     * Método que devuelve el nombre del centro de distribución.
     * 
     * @return El nombre del centro de distribución.
     */

    public String getNombre(){
        return this.nombre;
    }

    /**
     * Método que devuelve una ruta específica por su índice.
     * 
     * @param indice Índice de la ruta.
     * @return La ruta en el índice especificado o null si el índice es inválido.
     */
    public RutaReparto getRutas(int indice){
        if(indice < 0 || indice >= cantidadRutas()){
            return null;
        }
        return rutas[indice];
    }


    // Requerimiento 2.5: 
    // Metodo que recibe una clave (String), busca la ruta correspondiente
    // y regresa su indice (o -1 si no existe).
    /**
     * Método que busca una ruta por su clave.
     * 
     * @param clave Clave de la ruta.
     * @return El índice de la ruta o -1 si no existe.
     */
    public int buscarRuta(String clave){
        for(int i = 0; i < this.rutas.length; i++){
            if(this.rutas[i] != null && clave.equalsIgnoreCase(this.rutas[i].getClave())){
                return i;
            }
        }
        return -1;
    }
  
    // Requerimiento 2.6: 
    // Metodo que recibe un Dia y regresa la suma de ese dia en todas las rutas,
    // y metodo que regresa el objeto RutaReparto con mayor carga semanal.

    /**
     * Método que calcula el total de un día específico en todas las rutas.
     * 
     * @param dia Día de la semana al cual se le quiere calcular el total.
     * @return El total de la columna correspondiente o 0.0 si los parámetros son inválidos.
     */
    public double totalDia(Dia dia){
        double total = 0.0;
        for(int i = 0; i < rutas.length; i++){
            if (rutas[i] != null){
                total += rutas[i].getPesoRegistrado(dia);
            }
        }
        return total; 
 
    }
    
    /**
     * Método que encuentra la ruta con la mayor carga semanal.
     * 
     * @return La ruta con la mayor carga o null si no hay rutas.
     */
    public RutaReparto rutaMayorCarga(){
        RutaReparto mayor = null;
        for(int i = 0; i < this.rutas.length; i++){
            if(this.rutas[i] != null){
                if(mayor == null || this.rutas[i].cargaTotal() > mayor.cargaTotal()){
                    mayor = this.rutas[i];
                }
                }
               }
            return mayor;
            } 
     
    
    
    
    // Requerimiento 4.1: 
    // (Reto) Metodo sin parametros que regresa un nuevo arreglo RutaReparto[]
    // ordenado de mayor a menor carga semanal 

    //Solucion preliminar con algoritmo de la burbuja
    /**
     * Método que devuelve un nuevo arreglo RutaReparto[] ordenado de mayor a menor carga semanal.
     * 
     * @return Arreglo de rutas ordenadas de mayor a menor carga semanal.
     */
    public RutaReparto[] cargaOrdenada(){
        int rutasNoNulas = 0;
        for(int i = 0; i < this.rutas.length; i++){
            if(this.rutas[i] != null){
                rutasNoNulas++; 
            }
        } 

        //copiar las rutas no nulas a un nuevo arreglo
        RutaReparto[] ranking = new RutaReparto[rutasNoNulas];
       int indiceRanking = 0;
       for (int i = 0; i < this.rutas.length; i++) {
            if (this.rutas[i] != null) {
                ranking[indiceRanking] = this.rutas[i];
                indiceRanking++;
            }
        }

        //3.Ordenar el arreglo ranking de mayor a menor carga semanal usando el algoritmo de la burbuja
        
        for (int i = 0; i < ranking.length - 1; i++) {
            for (int j = 0; j < ranking.length - 1 - i; j++) {
                if (ranking[j].cargaTotal() < ranking[j + 1].cargaTotal()) {
                    RutaReparto temp = ranking[j];
                    ranking[j] = ranking[j + 1];
                    ranking[j + 1] = temp;
                }
            }
        }
        return ranking;
    }
    
}
