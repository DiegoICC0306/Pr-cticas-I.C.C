/**
 * Modela un envio postal base del sistema de mensajeria.
 *
 * @author Diego Emiliano Sánchez Chávez.
 * @version 2.0
 */
public class Envio implements Imprimible{

    // ATRIBUTOS
    // Declara aqui los atributos mostrados en el diagrama de clases.
    /**Codigo identificador del envio
     * 
     */ 
    private String codigo;
    /** Peso del envio en kilogramos
     * 
     */
    private double pesoKg;
    /** Tarifa base del envio
     * 
     */
    private double tarifaBase;
    /** Estado de entrega del envio
     * 
     */
    private boolean entregado;



    // CONSTRUCTORES Y METODOS
    
    /**
     * Constructor de la clase Envio.
     * @param codigo Código identificador del envio.
     * @param pesoKg Peso del envio en kilogramos.
     * @param tarifaBase Tarifa base del envio.
     */
    public Envio(String codigo, double pesoKg, double tarifaBase){

        if(codigo == null || codigo.trim().isEmpty()){
            this.codigo = "SIN-CODIGO";
        } else{
            this.codigo = codigo;
        }

        if(pesoKg > 0){
            this.pesoKg = pesoKg;
        } else{
            this.pesoKg = 1.0;
        }

        if(tarifaBase >= 0){
            this.tarifaBase = tarifaBase;
        } else{
            this.tarifaBase = 0.0;
        }

        this.entregado = false;

    }
    /**
     * Método para obtener el código del envío.
     * @return el código del envío.
     */
    public String getCodigo(){
        return this.codigo;
    }
    /**
     * Método para obtener el peso del envío.
     * @return el peso del envío en kilogramos.
     */
    public double getPesoKg(){
        return this.pesoKg;
    }
    /**
     * Método para obtener la tarifa base del envío.
     * @return la tarifa base del envío.
     */
    public double getTarifaBase(){
        return this.tarifaBase;
    }
    /**
     * Método para verificar si el envío está entregado.
     * @return true si el envío está entregado, false en caso contrario.
     */
    public boolean isEntregado(){
        return this.entregado;
    }

    /**
     * Método para marcar un envío como entregado.
     * @return true si el envío se marcó como entregado, false si ya estaba entregado.
     */
    public boolean marcarEntregado(){
    if(this.entregado){
        return false;
    }
    this.entregado = true;
    return true;
}

    /**
     * Método para calcular el costo del envío.
     * @return el costo del envío.
     */
    public double calcularCosto(){
        return tarifaBase + (pesoKg * 12.0);
    }

    /**
     * Método para obtener la representación en cadena del envío.
     * @return la representación en cadena del envío.
     */

    @Override
    public String toString(){
        return "Envio " + codigo + " | " + pesoKg + " kg | tarfia: " + tarifaBase + 
        " | " + (entregado ? "entregado" : "pendiente");
    }

    /**
     * Método para generar la ficha del envío.
     * @return La ficha del envío.
     */
    @Override
    public String generarFicha(){
        return "| Código: " + this.codigo + " | Peso: " + this.pesoKg + "kg | Tarifa: " + 
        this.tarifaBase + " | Entregado: " + (this.entregado ? "si" : "no");
    }
}
