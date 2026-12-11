/**
 * Representa de forma abstracta una unidad de reparto de la flota operativa.
 *
 * @author Diego Emiliano Sánchez Chávez.
 * @version 2.0
 */
public abstract class UnidadReparto implements Imprimible{

    /**
     * Clave identificadora de la unidad de reparto.
     */
    protected String claveUnidad;
    /**
     * Nombre del conductor.
     */
    protected String conductor;

    // CONSTRUCTORES Y METODOS
    
    /**
     * Constructor de la clase UnidadReparto.
     *
     * @param claveUnidad Clave identificadora de la unidad de reparto.
     * @param conductor Nombre del conductor.
     */
    public UnidadReparto(String claveUnidad, String conductor){
        if(claveUnidad == null || claveUnidad.trim().isEmpty()){
            this.claveUnidad = "No hay clave";
        }
        else{
            this.claveUnidad = claveUnidad;
        }

        if(conductor == null || conductor.trim().isEmpty()){
            this.conductor = "No hay conductor";
        }
        else{
            this.conductor = conductor;
        }
    }

    /**
     * Devuelve la clave identificadora de la camioneta.
     *
     * @return Clave de unidad.
     */
    public String getClaveUnidad(){
        return this.claveUnidad;
    }

    /**
     * Devuelve el nombre del conductor asignado.
     *
     * @return Nombre del conductor.
     */
    public String getConductor(){
        return this.conductor;
    }

    /**
     * Método abstracto para calcular el costo de la ruta.
     * @param km kilometros de la ruta.
     * @return El costo de la ruta.
     */
    public abstract double calcularCostoRuta(double km);

    
    /**
     * Calcula el gasto total de una flota de unidades de reparto.
     *
     * @param flota Arreglo de unidades de reparto.
     * @param km Kilómetros de la ruta.
     * @return El gasto total de la flota.
     */
    public static double calcularGastoFlota(UnidadReparto[] flota, double km){
        double gastoTotal = 0.0;
        if(flota != null){
            for(int i = 0; i < flota.length; i++){
                if(flota[i] != null){
                    gastoTotal = gastoTotal + flota[i].calcularCostoRuta(km);
                }
            }
        }
        return gastoTotal;
    }


    /**
     * Método que genera la ficha de la unidad de reparto.
     *
     * @return Texto con la información de la ficha.
     */
    @Override
    public  String generarFicha(){
        return "[FICHA UNIDAD] Unidad: " + this.claveUnidad
                + " | Conductor: " + this.conductor;
    }
}
