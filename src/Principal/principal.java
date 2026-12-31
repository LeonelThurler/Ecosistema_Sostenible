
package Principal;
import Entrada.verificador;
import Reglas.reglas;
/**
 *
 * @author Thurler
 */
public class principal {
    public static void main(String[] args) {
        int[] vector;
        int generaciones,tiempo,movimiento;
        vector=verificador.entrada(args);
        generaciones=vector[0];
        tiempo=vector[1];
        movimiento=vector[2];
        int contador=0;
        verificador.mostrarMatriz(verificador.matrizMapa);
        while(contador<generaciones){
            if (contador % 3 == 0 && contador!=0) { // solo cada 3 generaciones
                reglas.generarAgua(verificador.matrizMapa);
            }
            if(contador%2!=0){
                reglas.supervivenciaAnimal();
                reglas.supervivenciaArbol();
                reglas.generarArboles(verificador.matrizMapa);
                reglas.generarAnimales(verificador.matrizMapa);
                System.out.println("");
                timer(tiempo);
                verificador.mostrarMatriz(verificador.matrizMapa);
            }else if(contador%2==0){
                reglas.supervivenciaAnimal();
                reglas.supervivenciaArbol();
                reglas.movimientoAnimal(movimiento,verificador.matrizMapa);
                timer(tiempo);
                System.out.println("");
                verificador.mostrarMatriz(verificador.matrizMapa);
            }
            contador++;
        }
    }
    /**
     * Es simplemente un temporizador 
     * @param _tiempo es el parametro que representa el tiempo que quieres que pase entre generacion y generacion
     */
    public static void timer(int _tiempo){
                try{
                    Thread.sleep(_tiempo);
                }
                catch (Exception e) {
                    System.out.println(e.getMessage());
                }
    }
}
