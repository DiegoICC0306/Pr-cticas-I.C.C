/**
 * Programa de consola para procesar pesos diarios recibidos por linea de comandos.
 *
 * @author Diego Emiliano Sánchrez Chávez / Lopez Perez Luis Angel
 * @version 1.0
 */
public class ReporteCentro {

    /**
     * Punto de entrada por linea de comandos.
     *
     * @param args Argumentos esperados: {@code <nombreCentro> <peso1> [peso2 ...]}.
     */
    public static void main(String[] args) {
        // Requerimiento 3.1: 
        // Validar que args tenga al menos 2 elementos; si no, imprimir un
        // mensaje claro de uso.
        if (args.length < 2) {
            System.out.println("Uso incorrecto, debes proporcionar al menos el nombre del centro y un peso diario.");
            return;
        }

        // Requerimiento 3.2: 
        // Tomar args[0] como nombre del centro, convertir los parametros 
        // restantes (desde args[1]) a un double[], reutilizar el
        // metodo de promedio de AnalisisCarga e imprimir centro, dias, carga
        // total y promedio diario.

        
        String nombreCentro = args[0];
        double[] pesos = new double[args.length - 1];
        double pesoTotal = 0.0;
        for (int i = 1; i < args.length; i++) {
            pesos[i - 1] = Double.parseDouble(args[i]);
            pesoTotal += pesos[i - 1];
        }

        double promedioSemana = AnalisisCarga.promedio(pesos);

        System.out.println("Para " + nombreCentro + " (" + pesos.length + " dias): total " 
        + pesoTotal + " kg, y promedio: " + promedioSemana + " kg");
    }
}
