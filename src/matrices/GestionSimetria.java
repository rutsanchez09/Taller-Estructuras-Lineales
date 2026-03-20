package matrices;

import java.util.Random;
import java.util.Scanner;

public class GestionSimetria {
    public void ejecutarAnalisisSimetria() {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        System.out.println("--- Punto 13: Simetria y esquinas ---");
        System.out.print("Ingrese el tamaño n de la matriz cuadrada: ");
        int n = sc.nextInt();

        int[][] matriz = new int[n][n];

        
        System.out.println("\nMatriz generada:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = rd.nextInt(10); // Números pequeños para facilitar ver la simetría
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        //  Imprimir esquinas
        imprimirEsquinas(matriz, n);

        // Determinar si es simétrica
        if (esSimetrica(matriz, n)) {
            System.out.println("RESULTADO: La matriz ES simétrica.");
        } else {
            System.out.println("RESULTADO: La matriz NO es simétrica.");
        }
        System.out.println("-----------------------------------------------\n");
    }

    private void imprimirEsquinas(int[][] m, int n) {
        System.out.println("\nValores de las esquinas:");
        System.out.println("Superior Izquierda [0][0]: " + m[0][0]);
        System.out.println("Superior Derecha [0][" + (n-1) + "]: " + m[0][n-1]);
        System.out.println("Inferior Izquierda [" + (n-1) + "][0]: " + m[n-1][0]);
        System.out.println("Inferior Derecha [" + (n-1) + "][" + (n-1) + "]: " + m[n-1][n-1]);
    }

    private boolean esSimetrica(int[][] m, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // Si un solo elemento no coincide con su "espejo", no es simétrica
                if (m[i][j] != m[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }
}
