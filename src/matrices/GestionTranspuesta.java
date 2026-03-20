package matrices;

public class GestionTranspuesta {

    public void ejecutarTransposicion() {
    
        int[][] matrizOriginal = {
            {1, 2, 3},
            {4, 5, 6}
        };

        System.out.println("--- Punto 14: Matriz transpuesta -");
        
        System.out.println("Matriz Inicial (2x3):");
        imprimirMatriz(matrizOriginal);

        //  Transposición
        int[][] matrizTranspuesta = obtenerTranspuesta(matrizOriginal);

        System.out.println("\nMatriz Transpuesta (3x2):");
        imprimirMatriz(matrizTranspuesta);
        
        System.out.println("-----------------------------------------------\n");
    }

    // Método que realiza el cálculo 
    private int[][] obtenerTranspuesta(int[][] matriz) {
        int filasOriginal = matriz.length;
        int columnasOriginal = matriz[0].length;

        int[][] transpuesta = new int[columnasOriginal][filasOriginal];

        for (int i = 0; i < filasOriginal; i++) {
            for (int j = 0; j < columnasOriginal; j++) {
                // Intercambio de índices: la fila se vuelve columna
                transpuesta[j][i] = matriz[i][j];
            }
        }
        return transpuesta;
    }

    // Método para mostrar los datos 
    private void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
    }
}