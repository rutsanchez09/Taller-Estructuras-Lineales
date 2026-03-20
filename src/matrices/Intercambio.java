package matrices;

import java.util.Random;
import java.util.Scanner;

public class Intercambio {

    public void ejecutarIntercambioFilas() {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        System.out.println("--- Punto 15: Intercambio filas (m x n) ---");
        
        // Cargar dimensiones por teclado
        System.out.print("Ingrese el número de filas (m): ");
        int m = sc.nextInt();
        System.out.print("Ingrese el número de columnas (n): ");
        int n = sc.nextInt();

        // Validar que tengamos al menos 2 filas 
        if (m < 2) {
            System.out.println("Error: Se necesitan al menos 2 filas para realizar el intercambio.");
            return;
        }

        int[][] matriz = new int[m][n];

        //  aleatorios y mostrar original
        System.out.println("\nMatriz Original:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = rd.nextInt(100) + 1; // Números entre 1 y 100
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        // Intercambiar la primera fila (índice 0) con la segunda (índice 1)
        intercambiarFilas(matriz, 0, 1);

        // matriz resultante
        System.out.println("\nMatriz tras intercambiar Fila 1 y Fila 2:");
        imprimirMatriz(matriz);
        System.out.println("-----------------------------------------------\n");
    }

    private void intercambiarFilas(int[][] matriz, int filaA, int filaB) {
        // En Java, una fila de una matriz es en sí misma un arreglo.
        // Podemos intercambiar las referencias de memoria de las filas directamente.
        int[] temporal = matriz[filaA];
        matriz[filaA] = matriz[filaB];
        matriz[filaB] = temporal;
    }

    private void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
    }
}