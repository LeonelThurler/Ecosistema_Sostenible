
package Reglas;
import Entrada.verificador;
/**
 *
 * @author Thurler
 */
public class reglas {
    /**
     * Como su nombre indica esta funcion se invoca en el main para representar las reglas de supervivencia de un animal
     */
    public static void supervivenciaAnimal(){
        int maxAnimales = verificador.matrizMapa.length * verificador.matrizMapa[0].length;
        int[] posFila = new int[maxAnimales];
        int[] posColumna = new int[maxAnimales];
        int i,j;
        int contador=0;
        for (i = 0; i < verificador.matrizMapa.length; i++) {
            for (j = 0; j < verificador.matrizMapa[i].length; j++) {
                if (verificador.matrizMapa[i][j] == 2) { // Enconte un animal
                    posFila[contador] = i;//guardo la posicion de la fila del animal
                    posColumna[contador] = j;//guardo la posicion de la columna del animal
                    contador++;
                }
            }
        }
        for(i=0;i<contador;i++){
            if(encontrarAgua(posFila[i],posColumna[i],verificador.matrizMapa)==false){
                verificador.matrizMapa[posFila[i]][posColumna[i]]=0;
            }
            if(encontrarArbol(posFila[i],posColumna[i],verificador.matrizMapa)==false){
                verificador.matrizMapa[posFila[i]][posColumna[i]]=0;
            }
        }
    }
    /**
     * Cuando se invoca se encarga al entregarle las coordenadas de fila y columna de entregar un boolean de true o false si a encontrado en su vecindad interna o externa agua
     * @param fila 
     * @param columna
     * @param matriz
     * @return 
     */
    public static boolean encontrarAgua(int fila, int columna, int[][] matriz) {
        int nuevaFila,nuevaColumna;
        for (int i = -2; i <= 2; i++) {
            for (int j = -2; j <= 2; j++) {

                nuevaFila = fila + i;
                nuevaColumna = columna + j;

                // control de limites de la matriz mapa
                if (nuevaFila < 0 || nuevaFila >= matriz.length ||nuevaColumna < 0 || nuevaColumna >= matriz[0].length) {
                    continue;
                }

                if (matriz[nuevaFila][nuevaColumna] == 3) {
                    return true; // encontre agua
                }
            }
        }
        return false; // no encontre agua
    }
    /**
     * Cuando se invoca se encarga al entregarle las coordenadas de fila y columna de entregar un boolean de true o false si a encontrado en su vecindad interna o externa un arbol 
     * @param fila 
     * @param columna
     * @param matriz
     * @return 
     */
    public static boolean encontrarArbol(int fila, int columna, int[][] matriz) {
        int nuevaFila,nuevaColumna;
        for (int i = -2; i <= 2; i++) {
            for (int j = -2; j <= 2; j++) {

                nuevaFila = fila + i;
                nuevaColumna = columna + j;

                // control de límites de la matriz mapa
                if (nuevaFila < 0 || nuevaFila >= matriz.length ||nuevaColumna < 0 || nuevaColumna >= matriz[0].length) {
                    continue;
                }

                if (matriz[nuevaFila][nuevaColumna] == 1) {
                    return true; // encontrea al menos un arbo
                }
            }
        }
        return false; // no encontre ningun arbol
    }
    /**
     * Cuando se invoca se encarga de entregar un int si encuentra 2 o mas animales cerca de la coodernada
     * @param fila 
     * @param columna
     * @param matriz
     * @return 
     */
    public static int encontrarAnimalInterno(int fila, int columna, int[][] matriz) {
        int nuevaFila,nuevaColumna;
        int contador = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {

                nuevaFila = fila + i;
                nuevaColumna = columna + j;

                // control de limites de la matriz mapa
                if (nuevaFila < 0 || nuevaFila >= matriz.length ||nuevaColumna < 0 || nuevaColumna >= matriz[0].length) {
                    continue;
                }

                if (matriz[nuevaFila][nuevaColumna] == 2) {
                    contador++;
                }
            }
        }
        return contador; 
    }    
    /**
     * Cuando se invoca se encarga al entregarle las coordenadas de fila y columna de entregar un boolean de true o false si a encontrado en su vecindad interna un arbol 
     * @param fila 
     * @param columna
     * @param matriz
     * @return 
     */
    public static boolean encontrarArbolesInternos(int fila, int columna, int[][] matriz) {
        int nuevaFila,nuevaColumna;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                //if (df == 0 && dc == 0) continue;

                nuevaFila = fila + i;
                nuevaColumna = columna + j;

                // control de límites de la matriz mapa
                if (nuevaFila < 0 || nuevaFila >= matriz.length ||nuevaColumna < 0 || nuevaColumna >= matriz[0].length) {
                    continue;
                }

                if (matriz[nuevaFila][nuevaColumna] == 1) {
                    return true; // encontrea al menos un arbo
                }
            }
        }
        return false; // no encontre ningun arbol
    }

    /**
     * Como su nombre indica esta funcion se invoca en el main para representar las reglas de supervivencia de un arbol
     */
    public static void supervivenciaArbol(){
        int filas = verificador.matrizMapa.length;
        int columnas = verificador.matrizMapa[0].length;

        int[] posFila = new int[filas * columnas];
        int[] posColumna = new int[filas * columnas];
        int contador = 0;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (verificador.matrizMapa[i][j] == 1) { // Encontré un árbol
                    posFila[contador] = i;
                    posColumna[contador] = j;
                    contador++;
                }
            }
        }

        for (int i = 0; i < contador; i++) {
            if (!encontrarAgua(posFila[i], posColumna[i], verificador.matrizMapa)) {
                verificador.matrizMapa[posFila[i]][posColumna[i]] = 0;
            }
        }
    }

    /**
     * Esta funcion como su nombre indica genera animales al pasarle la matrizMapa, evalua si hay agug, arboles cerca y animales cerca
     * @param matriz 
     */
    public static void generarAnimales(int[][] matriz) {
        int filas = matriz.length;
        int columnas = matriz[0].length;
        
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (matriz[i][j] == 0) { // celda vacía
                    boolean hayAgua = encontrarAgua(i, j, matriz);
                    boolean hayArboles = encontrarArbol(i, j, matriz);
                    int hayAnimalCerca=encontrarAnimalInterno(i,j,matriz);

                    if (hayAgua && hayArboles && hayAnimalCerca==2) {
                        matriz[i][j] = 2; // nace un animal
                        return; // solo 1 por invocacion
                        }
                    }
                }
            }
        }    
    
    /**
     * Esta funcion como su nombre indica mueve a un animal si se da las condiciones
     * @param matriz 
     */
    public static void movimientoAnimal(int _movimiento, int[][] matrizMapa) {
        int filas = matrizMapa.length;
        int columnas = matrizMapa[0].length;
        for (int i = 0; i < filas; i++) {
            if(_movimiento==1){
                for (int j = columnas-1; j >= 0 ; j--)//recorro al reves (de derecha a izquierda) las columnas de la matriz porque asi no me cuenta 2 veces el animal recien movido, porque sino se mueve 2 veces
                {
                    if (matrizMapa[i][j] == 2) { // encontre un animal
                        int nuevaFila = i;
                        int nuevaColumna = j;

                        // calculo nueva posicion segun movimiento
                        switch (_movimiento) {
                            case 1: nuevaColumna = j + 1; break; // derecha
                            case 2: nuevaFila = i + 1; break;    // abajo
                            case 3: nuevaColumna = j - 1; break; // izquierda
                            case 4: nuevaFila = i - 1; break;    // arriba
                        }

                        // control de limites
                        if (nuevaFila < 0 || nuevaFila >= filas || nuevaColumna < 0 || nuevaColumna >= columnas) {
                            continue; // si se sale de la matriz, no se mueve
                        }

                        // reglas de movimiento
                        if (matrizMapa[nuevaFila][nuevaColumna] == 0) {
                            // celda vacia se mueve
                            matrizMapa[nuevaFila][nuevaColumna] = 2;
                            matrizMapa[i][j] = 0;
                        } else if (matrizMapa[nuevaFila][nuevaColumna] == 1) {
                            // celda con arbol lo consume y se mueve
                            matrizMapa[nuevaFila][nuevaColumna] = 2;
                        matrizMapa[i][j] = 0;
                        } else if (matrizMapa[nuevaFila][nuevaColumna] == 3) {
                            // celda con agua no se mueve
                            continue;
                        } else if (matrizMapa[nuevaFila][nuevaColumna] == 2) {
                            // celda con otro animal no se mueve
                            continue;
                            }
                        }
                    }
            }else{
                for (int j = 0; j < columnas ; j++)//recorro izquierda a derecha cuando el movimiento es a la derecha las columnas de la matriz porque asi no me cuenta 2 veces el animal recien movido, porque sino se mueve 2 veces
                {
                    if (matrizMapa[i][j] == 2) { // encontré un animal
                        int nuevaFila = i;
                        int nuevaColumna = j;

                        // calculo nueva posicion segun movimiento
                        switch (_movimiento) {
                            case 1: nuevaColumna = j + 1; break; // derecha
                            case 2: nuevaFila = i + 1; break;    // abajo
                            case 3: nuevaColumna = j - 1; break; // izquierda
                            case 4: nuevaFila = i - 1; break;    // arriba
                        }

                        // control de limites
                        if (nuevaFila < 0 || nuevaFila >= filas || nuevaColumna < 0 || nuevaColumna >= columnas) {
                            continue; // si se sale de la matriz, no se mueve
                        }

                        // reglas de movimiento
                        if (matrizMapa[nuevaFila][nuevaColumna] == 0) {
                            // celda vacia = se mueve
                            matrizMapa[nuevaFila][nuevaColumna] = 2;
                            matrizMapa[i][j] = 0;
                        } else if (matrizMapa[nuevaFila][nuevaColumna] == 1) {
                            // celda con arbol = lo consume y se mueve
                            matrizMapa[nuevaFila][nuevaColumna] = 2;
                        matrizMapa[i][j] = 0;
                        } else if (matrizMapa[nuevaFila][nuevaColumna] == 3) {
                            // celda con agua = no se mueve
                            continue;
                        } else if (matrizMapa[nuevaFila][nuevaColumna] == 2) {
                            // celda con otro animal = no se mueve
                            continue;
                            }
                        }
                    }
                }
            }
        }


    /**
     * Esta funcion como su nombre indica genera arboles al pasarle la matrizMapa
     * @param matriz 
     */
    public static void generarArboles(int[][] matriz) {
        int filas = matriz.length;
        int columnas = matriz[0].length;
        
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (matriz[i][j] == 0) { // celda vacía
                    //boolean hayAgua = encontrarAgua(i, j, matriz);
                    boolean hayArbolCerca = encontrarArbolesInternos(i, j, matriz);

                    if (/*hayAgua && */hayArbolCerca) {
                        matriz[i][j] = 1; // nace un arbol
                        return; // solo genera 1 por invocacion
                        }
                    }
                }
            }
        }
    /**
     * Esta funcion como su nombre indica genera agua al pasarle la matrizMapa
     * @param matriz 
     */
    public static void generarAgua(int[][] matriz) {
        int filas = matriz.length;
        int columnas = matriz[0].length;

        // recorro desde la segunda fila (i=1), porque la primera no tiene fila de arriba
        for (int i = 1; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                // solo nace agua si la celda esta vacía
                if (matriz[i][j] == 0) {
                    // verifico si en la fila de arriba hay agua en la misma columna
                    if (matriz[i-1][j] == 3) {
                        matriz[i][j] = 3; // nace agua
                        return; //solo se genera un agua por generacion multiplo de 3
                    }
                }
            }
        }
    }


}
