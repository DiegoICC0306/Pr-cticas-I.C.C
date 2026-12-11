/**
 * Modela un envio urgente con despacho prioritario y seguro opcional para
 * contenido fragil.
 *
 * @author Diego Emiliano Sánchez Chávez
 * @version 2.0
 */
public class EnvioExpress extends Envio implements Asegurable{

    /**
     * Indica si el envío requiere seguro para productos frágiles.
     */
    private boolean seguroFragil;

    // CONSTRUCTORES Y METODOS
   

   /**
     * Constructor de la clase EnvioExpress.
     * @param codigo Código del envío.
     * @param pesoKg Peso del envío en kilogramos.
     * @param tarifaBase Tarifa base del envío.
     */
    public EnvioExpress(String codigo, double pesoKg, double tarifaBase){
        super(codigo, pesoKg, tarifaBase);
        this.seguroFragil = false;
    }


    /**
     * Método para obtener el estado del seguro para productos frágiles.
     * @return true si el envío requiere seguro para productos frágiles, false en caso contrario.
     */
    public boolean isSeguroFragil(){
        return this.seguroFragil;
    }

    /**
     * Método para activar o desactivar el seguro para productos frágiles.
     * @param activar true para activar el seguro, false para desactivarlo.
     * @return true si se pudo cambiar el estado del seguro, false en caso contrario.
     */
    public boolean activarSeguroFragil(boolean activar){
        if (super.isEntregado()) {
        return false;
    }
    if (activar) {
        if (super.getPesoKg() <= 25.0) {
            this.seguroFragil = true;
            return true; 
        }
        return false; 
    }
    this.seguroFragil = false;
    return true; 
}
    /**
     * Método para calcular el costo del envío express.
     * @return El costo del envío express.
     */
    @Override
    public double calcularCosto(){
        double costo = super.calcularCosto() + 50.0;
        if(this.seguroFragil){
            costo += 30.0;
        }
        return costo;
    }
    /**
     * Método para obtener la representación en cadena del envío express.
     * @return La representación en cadena del envío express.
     */
    @Override
    public String toString(){
        return "[Express] " + super.toString() + " | requiere seguro: " + 
        (this.seguroFragil ? "si" : "no" );
    }
    

    /**
     * Método para calcular el monto de cobertura del envío express.
     * @return El monto de cobertura del envío express.
     */
    @Override
    public double calcularMontoCobertura(){
        if(this.seguroFragil){
            return 5000.0;
        }
        return 0.0;
    }
}
