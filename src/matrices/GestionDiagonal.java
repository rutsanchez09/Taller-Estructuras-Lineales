package matrices;

import java.util.Random;
import java.util.Scanner;

public class GestionDiagonal {

    public void ejecutarSumaDiagonalOpuesta() {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        System.out.println("--- Punto 12: Sumatoria diagonal opuesta (-50 a 50) ---");
        
        System.out.print("Ingrese el tamaño n de la matriz cuadrada: ");
        int n = sc.nextInt();

        int[][] matriz = new int[n][n];
        int sumatoria = 0;

        // llenar Matriz y mostrarla
        System.out.println("\nMatriz generada:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // Rango de -50 a 50
                matriz[i][j] = rd.nextInt(101) - 50; 
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        // 2. Calcular sumatoria de diagonal opuesta
        // La diagonal opuesta son las posiciones [i][n - 1 - i]
        System.out.print("\nElementos de la diagonal opuesta: ");
        for (int i = 0; i < n; i++) {
            int valor = matriz[i][n - 1 - i];
            System.out.print(valor + " ");
            sumatoria += valor;
        }

        System.out.println("\nLa sumatoria total es: " + sumatoria);
        System.out.println("-----------------------------------------------\n");
    }
}