/**
 * Modela una sucursal del centro de mensajeria que administra un conjunto de
 * envios registrados e imprime fichas de resumen.
 *
 * @author Diego Emiliano Sánchez Chávez.
 * @version 2.0
 */
public class CentroMensajeria{

    // ATRIBUTOS

    /**
     * Nombre de la sucursal del centro de mensajeria.
     */
    private String nombreSucursal;

    /**
     * Arreglo de envíos registrados en la sucursal.
     */
    private Envio[] envios;


    // CONSTRUCTORES Y METODOS
    /**
     * Constructor de la clase CentroMensajeria.
     * @param nombreSucursal Nombre de la sucursal del centro de mensajeria.
     * @param envios Arreglo de envíos registrados en la sucursal.
     */
    public CentroMensajeria(String nombreSucursal, Envio[] envios){
        if(nombreSucursal == null || nombreSucursal.trim().isEmpty()){
            this.nombreSucursal = "Sin nombre de sucursal";
        }
        else{
            this.nombreSucursal = nombreSucursal;
        }
        if(envios == null || envios.length < 0){
            this.envios = new Envio[0];
        }
        else{
            this.envios = envios;
        }
        }

    /**
     * Método para calcular el costo de todos los envíos no nulos.
     * @return El costo total de los envíos.
     */
    public double calcularTotalEnvios(){
        double totalSuma = 0.0;
        if(this.envios != null){
        for(int i = 0; i < this.envios.length; i++){
            if(this.envios[i] != null){
                totalSuma = totalSuma + envios[i].calcularCosto();
            }
            }
        }
        return totalSuma;
    }

    /**
     * Método para asegurar los enviós express pendientes.
     * @return El total de paquetes a los que se les activo el seguro.
     */

    public int asegurarExpressPendientes(){
        int totalesAsegurados = 0;
         for(int i = 0; i < this.envios.length; i++){
            if(envios[i] instanceof EnvioExpress){
                EnvioExpress express = (EnvioExpress) envios[i];
                if (!express.isEntregado() && !express.isSeguroFragil() && express.getPesoKg() <= 25.0) {
                   
                    if (express.activarSeguroFragil(true)) {
                        totalesAsegurados++;
                }
            }
        }
         }
        return totalesAsegurados;
    }
    
    /**
     * Método para imprimir las fichas de los elementos no nulos.
     * @param elementos EL arreglo de los elementos que se van a imprimir.
     * @return El total de fichas impresas.
     */
    
    public int imprimirFichas(Imprimible[] elementos){
        System.out.println("Sucursal: " + this.nombreSucursal);
        int fichasImpresas = 0;
        for(int i = 0; i < elementos.length; i++){
            if(elementos[i] != null){
                elementos[i].generarFicha();
                fichasImpresas++;
            }
        }
        return fichasImpresas;
    }
}
