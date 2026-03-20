package matrices;
import java.util.Random;
import java.util.Scanner;

public class GestionMatrices {

    public void ejecutarBusquedaMatriz() {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        System.out.println("--- Punto 11: Matriz aleatoria y busqueda ---");
        
        // dimensiones 
        System.out.print("Ingrese número de filas (m): ");
        int m = sc.nextInt();
        System.out.print("Ingrese número de columnas (n): ");
        int n = sc.nextInt();

        int[][] matriz = new int[m][n];

        // rellenar  números aleatorios 
        System.out.println("\nMatriz generada:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = rd.nextInt(50) + 1;
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println(); // Salto de línea por cada fila
        }

        
        System.out.print("\nIngrese el número entero a buscar en la matriz: ");
        int buscar = sc.nextInt();

        //  Determinar posición 
        buscarPrimeraOcurrencia(matriz, buscar);
    }

    private void buscarPrimeraOcurrencia(int[][] matriz, int objetivo) {
        boolean encontrado = false;

        // Recorremos filas (i) y columnas (j)
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == objetivo) {
                    System.out.println("¡Encontrado! El número " + objetivo + 
                                       " está en la posición: Fila " + i + ", Columna " + j);
                    encontrado = true;
                    break; // Rompe el ciclo de las columnas
                }
            }
            if (encontrado) break; // Rompe el ciclo de las filas
        }

        if (!encontrado) {
            System.out.println("El número " + objetivo + " no se encuentra en la matriz.");
        }
        System.out.println("-------------------------------------------\n");
    }
}