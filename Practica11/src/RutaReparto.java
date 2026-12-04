/**
 * Modela una ruta de reparto encapsulando su clave, ciudad destino y un arreglo
 * con las cargas diarias registradas en kilogramos.
 *
 * @author Diego Emiliano Sánchrez Chávez / Lopez Perez Luis Angel
 * @version 1.0
 */

    // ATRIBUTOS
    // Declara aqui los atributos necesarios
public class RutaReparto {

    private String clave;

    private String destino;

    private double[] cargasDiarias;

    // CONSTRUCTORES Y METODOS
    // Requerimiento 2.1: 
    // Constructor que recibe clave, destino y arreglo double[] de cargas,
    // Agrega los metodos de consulta para los atributos 
    /**
     * Constructor para crear una ruta de reparto.
     * 
     * @param clave Clave de la ruta.
     * @param destino Destino de la ruta.
     * @param cargasDiarias Arreglo con las cargas diarias.
     */
     public RutaReparto(String clave, String destino, double[] cargasDiarias) {
        this.clave = clave;
        this.destino = destino;
        this.cargasDiarias = cargasDiarias;
    }
    /**
     * Método que devuelve la clave de la ruta.
     * 
     * @return La clave de la ruta.
     */
     public String getClave(){
        return this.clave;
     }
    /**
     * Método que devuelve el destino de la ruta.
     * 
     * @return El destino de la ruta.
     */
    public String getDestino(){
        return this.destino;
    }
    /**
     * Método que devuelve el peso registrado para un día específico.
     * 
     * @param dia Día de la semana.
     * @return El peso registrado para el día o 0.0 si los parámetros son inválidos.
     */
    public double getPesoRegistrado(Dia dia) {
        if (dia == null || cargasDiarias == null) {
            return 0.0;
        }
        int indice = dia.ordinal();
        if (indice < 0 || indice >= cargasDiarias.length) {
            return 0.0;
        }
        return cargasDiarias[indice];
    }
    // Requerimiento 2.2: 
    // Metodo que regresa la carga total semanal de la ruta y metodo que
    // regresa su promedio diario reutilizando AnalisisCarga. 

    /**
     * Método que calcula la carga total semanal.
     * 
     * @return La carga total semanal.
     */
    public double cargaTotal(){
        double sumaSemana = 0.0;
        for(int i = 0; i < cargasDiarias.length; i++){
            sumaSemana += cargasDiarias[i];
        }
        
        return sumaSemana; 
    }
    
    /**
     * Método que calcula el promedio diario de la carga.
     * 
     * @return El promedio diario de la carga.
     */
    public double promedioDiario() {
        return AnalisisCarga.promedio(cargasDiarias);
    }
    
    // Requerimiento 2.3: 
    // Metodo para generar una cadena (String) que incluya clave, destino y total
    // semanal (por ejemplo: "Ruta-0, destino: Monterrey, total carga: 62.0").

    /**
     * Método que devuelve una representación String de la ruta.
     * 
     * @return La cadena que representa la ruta.
     */
    @Override
    public String toString(){
        return clave + ", destino: " + destino + ", total carga: " + cargaTotal();
    }
}
