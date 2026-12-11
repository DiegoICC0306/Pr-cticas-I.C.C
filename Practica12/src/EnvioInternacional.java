/**
 * Modela un envio internacional con destino a otra ciudad y seguro para paquetes frágiles si se llega a requerir.
 *
 * @author Diego Emiliano Sánchez Chávez
 * @version 2.0
 */
public class EnvioInternacional extends Envio implements Asegurable{

    /**
     * Ciudad de destino del envio internacional.
     */
    private String ciudad;
    /**
     * Indica si el producto es frágil.
     */
    private boolean esProductoFragil;
    

    // CONSTRUCTORES Y MÉTODOS.

    /**
     * Constructor de la clase EnvioInternacional.
     *
     * @param codigo Código del envío.
     * @param pesoKg Peso del envío en kilogramos.
     * @param tarifaBase Tarifa base del envío.
     * @param ciudad Ciudad de destino del envío.
     * @param esProductoFragil Indica si el producto es frágil.
     */
    public EnvioInternacional(String codigo, double pesoKg, double tarifaBase, String ciudad, boolean esProductoFragil){
        super(codigo, pesoKg, tarifaBase);
        if(ciudad == null || ciudad.trim().isEmpty()){
            this.ciudad = "SIN-CIUDAD";
        } else{
            this.ciudad = ciudad;
        }

        this.esProductoFragil = esProductoFragil;
        }


    /**
     * Método para calcular el costo del envío internacional.
     * @return El costo del envío internacional.
     */
    @Override
    public double calcularCosto(){
        double costo = super.calcularCosto() + 100.0;
        if(this.esProductoFragil){
            costo += 50.0;
        }
        return costo;
    }


    /**
     * Método para obtener la representación en cadena del envío internacional.
     * @return La representación en cadena del envío internacional.
     */
    @Override
    public String toString(){
       return "[Internacional] " + super.toString() + " | Ciudad de destino: " + this.ciudad + " | es un producto frágil? : " + 
        (this.esProductoFragil ? "si" : "no" );
    }


    /**
     * Método para calcular el monto de cobertura del envío internacional.
     * @return El monto de cobertura del envío internacional.
     */
    @Override
    public double calcularMontoCobertura(){
        if(this.esProductoFragil){
            return 10000.0;
        }
        return 3000.0;
    }

    }


