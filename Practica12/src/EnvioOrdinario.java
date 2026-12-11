/**
 * Modela un envio ordinario con plazo estimado en dias y posible descuento por
 * entrega en sucursal.
 *
 * @author Diego Emiliano Sánchez Chávez.
 * @version 2.0
 */
public class EnvioOrdinario extends Envio{

    
    /**
     * Dias estimados para la entrega del envio ordinario.
     */
    private int diasEstimados;
    /**
     * Indica si el envio se entrega en sucursal.
     */
    private boolean entregaEnSucursal;

    // CONSTRUCTORES Y METODOS

    /**
     * Constructor de la clase EnvioOrdinario.
     *
     * @param codigo Código del envío.
     * @param pesoKg Peso del envío en kilogramos.
     * @param tarifaBase Tarifa base del envío.
     * @param diasEstimados Días estimados para la entrega.
     * @param entregaEnSucursal Indica si el envío se entrega en sucursal.
     */
    public EnvioOrdinario(String codigo, double pesoKg, double tarifaBase, 
        int diasEstimados, boolean entregaEnSucursal){
        super(codigo, pesoKg, tarifaBase);


        if(diasEstimados >= 1){
            this.diasEstimados = diasEstimados;        
        } else{
            this.diasEstimados = 1;
        }

        this.entregaEnSucursal = entregaEnSucursal;

}

/**
 * Método para obtener el código del envío ordinario.
 * @return El código del envío ordinario.
 */

public String getCodigo(){
    return super.getCodigo();
}

/**
 * Método para obtener el peso en kilogramos del envío ordinario.
 * @return El peso en kilogramos del envío ordinario.
 */

public double getPesoKg(){
    return super.getPesoKg();
}

/**
 * Método para obtener la tarifa base del envío ordinario.
 * @return La tarifa base del envío ordinario.
 */

public double getTarifaBase(){
    return super.getTarifaBase();
}

/**
 * Método para obtener los días estimados del envío ordinario.
 * @return Los días estimados del envío ordinario.
 */

public int getDiasEstimados(){
    return this.diasEstimados;
}

/**
 * Método para ver si el envío ordinario se entrega en sucursal.
 * @return true si se entrega en sucursal, false en caso contrario.
 */

public boolean isEntregaEnSucursal(){
    return this.entregaEnSucursal;
}


/**
 * Método para calcular el costo del envío ordinario.
 * @return El costo del envío ordinario.
 */

@Override
public double calcularCosto(){

    double costo = super.calcularCosto();

    if(this.entregaEnSucursal){
        costo = costo * (0.85);
    }
    return costo;
}

/**
 * Método para obtener la representación en cadena del envío ordinario.
 * @return La representación en cadena del envío ordinario.
 */
@Override
public String toString(){
    return "[Ordinario] " + super.toString() + " | días: " + diasEstimados + 
    " | sucursal: " + (this.entregaEnSucursal ? "si" : "no");
}
    
}
