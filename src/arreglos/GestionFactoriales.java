package arreglos;

import java.util.Random;
import java.util.Scanner;

public class GestionFactoriales {
    private int[] numeros;
    private long[] factoriales;

    public void procesarFactoriales() {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        System.out.println("--- Punto 3: Factoriales de números aleatorios ---");
        System.out.print("¿Cuántos números desea generar (n)? ");
        int n = sc.nextInt();

        numeros = new int[n];
        factoriales = new long[n];

        for (int i = 0; i < n; i++) {
            
            numeros[i] = rd.nextInt(21); 
            factoriales[i] = calcularFactorial(numeros[i]);
        }

        imprimirResultados();
    }

    private long calcularFactorial(int num) {
        long resultado = 1;
        for (int i = 1; i <= num; i++) {
            resultado *= i;
        }
        return resultado;
    }

    private void imprimirResultados() {
        System.out.println("\n=== Resultados de factoriales ===");
        System.out.printf("%-12s | %-20s%n", "Número (n)", "Factorial (n!)");
        System.out.println("-------------------------------------------");
        
        for (int i = 0; i < numeros.length; i++) {
            System.out.printf("%-12d | %-20d%n", numeros[i], factoriales[i]);
        }
        System.out.println();
    }
}