package Entrada;
/**
 *
 * @author Thurler
 */
public class verificador {
    public static int[][] matrizMapa;
    /**
     * Esta funcion se invoca en el main para verificar los datos de entrada y cargar la matrizMapa
     * @param valores son los parametros que se carga por la consola
     * @return vector[] retorna los valores de generaciones, tiempo y movimiento en un vector
     */
    public static int[] entrada(String[] valores) {
        int i,j,anchop=0, altop=0,tiempop=-1,movimientop=-1;//la P al final significa valores preeliminares para luego validarlos y guardalo en otras variables si son correctas
        String mapa=null;
        int ancho=0, alto=0, generaciones=-1,tiempo,movimiento;
        // Creo un nuevo array con los argumentos en minúsculas
        String[] argumentos = new String[valores.length];
        for (i = 0; i < valores.length; i++) {
            argumentos[i] = valores[i].toLowerCase(); // cada argumento en minúsculas
        }

        // Guardo los argumentos CLI en variables
        for(j=0; j<argumentos.length;j++){
            if(argumentos[j].startsWith("w=")) {
                anchop =Integer.parseInt(argumentos[j].substring(2));
            }else if (argumentos[j].startsWith("h=")){
                altop= Integer.parseInt(argumentos[j].substring(2));
            }else if (argumentos[j].startsWith("g=")){
                generaciones= Integer.parseInt(argumentos[j].substring(2));
            }else if (argumentos[j].startsWith("s=")){
                tiempop= Integer.parseInt(argumentos[j].substring(2));
            }else if (argumentos[j].startsWith("n=")){
                movimientop= Integer.parseInt(argumentos[j].substring(2));
            }else if (argumentos[j].startsWith("m=")){
                mapa= argumentos[j].substring(2);
            }
        }
        //Verifico que los valores sean los correctos
        if ((anchop == 5 || anchop  == 10 || anchop == 15 || anchop == 20 || anchop == 40 || anchop == 80)) {
            //System.out.println("Valor del ancho de la matriz es valido");
            ancho=anchop;
        }else{
            //System.out.println("El valor del ancho de la matriz no es valido");
        }
        if ((altop == 5 || altop  == 10 || altop == 15 || altop == 20 || altop == 40)) {
            //System.out.println("Valor del alto de la matriz es valido");
            alto=altop;
        }else{
            //System.out.println("El valor del alto de la matriz no es valido");
        }if ((tiempop == 0 || tiempop  == 250 || tiempop == 500 || tiempop == 1000 || tiempop == 5000)) {
            //System.out.println("Valor del tiempo es valido");
            tiempo=tiempop;
        }else{
            //System.out.println("El valor del tiempo no es valido");
            tiempo=-1;
        }if ((movimientop == 1 || movimientop  == 2 || movimientop == 3 || movimientop == 4)) {
            //System.out.println("Valor del movimiento es valido");
            movimiento=movimientop;
        }else{
            //System.out.println("El valor del movimiento no es valido");
            movimiento=1;//valor por default
        }
        // Genero la matriz del mapa
        matrizMapa= new int [alto][ancho];
        
        matrizMapa=inicializarMatriz(matrizMapa);
        
        matrizMapa=rellenarMatriz(matrizMapa,mapa);
        
        imprimirParametros(ancho,alto,generaciones,tiempo,mapa,movimiento);

        //mostrarMatriz(matrizMapa);
        
        int[] vector={generaciones,tiempo,movimiento};
        
        return vector;
    }
    /**
     * Esta funcion imprime los parametros en pantalla una vez invocada en el main
     * @param ancho
     * @param alto
     * @param generaciones
     * @param tiempo
     * @param mapa
     * @param movimiento 
     */
    static void imprimirParametros(int ancho,int alto,int generaciones,int tiempo,String mapa,int movimiento){
        if(ancho!=0){
            System.out.println("width=["+ancho+"]");
        }else{
            System.out.println("width=[invalido]");
        }
        if(alto!=0){
            System.out.println("height= ["+alto+"]");
        }else{
            System.out.println("height=[invalido]");
        }if(generaciones!=-1){
            System.out.println("generations= ["+generaciones+"]");
        }else{
            System.out.println("generations=[no presente]");
        }if(tiempo!=-1){
            System.out.println("speed= ["+tiempo+"]");
        }else{
            System.out.println("speed=[no presente]");
        }if(mapa!=null){
            System.out.println("mapa= ["+mapa+"]");
        }else{
            System.out.println("mapa=[no presente]");
        }if(movimiento!=-1){
            System.out.println("n=["+movimiento+"]");
        }else{
            System.out.println("n=[no presente]");
        }
    }
    
    /**
     * Esta funcion la invoco para rellenar la matriz con ceros
     * @param matriz es la matriz a rellenar con 0
     * @return matriz es la matriz ya rellenada con ceros
     */
    static int[][] inicializarMatriz(int[][] matriz){
        //inicializo la matriz con 0 en todas las casillas
        for(int i=0;i<matriz.length;i++){
            for(int j=0;j<matriz[i].length;j++){
                matriz[i][j]=0;
            }
        }
        return matriz;
    }
    
    /**
     * Esta funciona la invoco en el main para rellenar la matriz en funcion del String mapa
     * @param matriz es la matriz previamente inicializada con ceros
     * @param mapa es la palabra que contiene los patrones para generar la matriz
     * @return matriz esta matriz ya tiene el mapa seteado en sus casilleros
     */
    static int[][] rellenarMatriz(int[][] matriz,String mapa){
        // Relleno la matriz en funcion de la variable mapa
        if(mapa!=null){
            if(mapa.equals("rnd")){
                for (int i = 0; i < matriz.length; i++) {
                    for (int j = 0; j < matriz[i].length; j++) {
                        matriz[i][j]=(int) (Math.random() * 4);//rellena la matriz con numeros random entre 0 y 4
                    }
                }
            }else{
                String[] vector = mapa.split("#");//Separo los numeros de los astericos
                for (int i = 0; i < matriz.length; i++) {
                    String fila;
                    if (i < vector.length) {
                        fila = vector[i];
                    } else {
                        fila = "";
                    }
                    for (int j = 0; j < matriz[i].length; j++) {
                        if (j < fila.length()) {
                            matriz[i][j] = Character.getNumericValue(fila.charAt(j));
                        }
                    }
                }
            }
        }
        return matriz;
    }
    
    
    /**
     * Esta funcion lo unico que hace es imprimir en pantalla la matriz con iconos
     * @param matriz es la matriz a imprimir
     */
    public static void mostrarMatriz(int[][]matriz){
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                switch (matriz[i][j]) {
                    case 0: 
                        System.out.print(". "); 
                        break;   // vacío
                    case 1: 
                        System.out.print("🌲 "); 
                        break;  // árbol
                    case 2: 
                        System.out.print("🐑 "); 
                        break;  // animal
                    case 3: 
                        System.out.print("💧 "); 
                        break;  // agua
                    default:
                        System.out.print("? "); 
                        break; // error
                }
            }
            System.out.println(); // salto de línea al terminar cada fila
        }
    }
    
    /**
     * Esta funcion lo unico que hace es imprimir en pantalla la matriz 
     * @param matriz es la matriz a imprimir
     */
    public static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " "); // imprime en la misma línea
            }
            System.out.println(); // salto de línea al terminar la fila
        }
    }

    
}


