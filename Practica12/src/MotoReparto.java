/**
 * Modela una motocicleta de reparto perteneciente a la flota ligera de la empresa.
 *
 * @author Diego Emiliano Sánchez Chávez.
 * @version 2.0
 */
public class MotoReparto extends UnidadReparto implements Imprimible{

   /**
    * Cilindrada de la motocicleta en centímetros cúbicos.
    */
    private int cilindradaCc;

    // CONSTRUCTORES Y METODOS


    /**
     * Constructor de la clase MotoReparto.
     *
     * @param claveUnidad Clave identificadora de la motocicleta.
     * @param conductor Nombre del conductor.
     * @param cilindradaCc Cilindrada de la motocicleta en centímetros cúbicos.
     */
    public MotoReparto(String claveUnidad, String conductor, int cilindradaCc){
        super(claveUnidad, conductor);
        if(cilindradaCc >= 50){
            this.cilindradaCc = cilindradaCc;
        }
        else{
            this.cilindradaCc = 125;
        }
    }


    /**
     * Método que devuelve la cilindrada de la motocicleta en centímetros cúbicos.
     *
     * @return Cilindrada en cc.
     */
    public int getCilindradaCc(){
        return this.cilindradaCc;
    }

    /**
     * Método que calcula el costo de la ruta para la motocicleta.
     *
     * @param km Kilómetros de la ruta.
     * @return El costo de la ruta.
     */

    @Override
    public double calcularCostoRuta(double km){
        if(km > 15.0){
            return (km * 3.5) + 25.0;
        }
        else if(km <= 0){
            return 0.0;
        }
        else{
            return (km * 3.5);
        }
    }

    /**
     * Método que genera la ficha de la motocicleta.
     *
     * @return Texto con la información de la ficha.
     */
    @Override
    public String generarFicha() {
        return "[FICHA UNIDAD] Moto: " + this.claveUnidad
                + " | Conductor: " + this.conductor + 
                " | Cilindrada: " + this.cilindradaCc + " cc";
    }

}