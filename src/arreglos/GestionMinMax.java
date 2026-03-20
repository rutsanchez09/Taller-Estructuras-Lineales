package arreglos;

import java.util.Random;

public class GestionMinMax {
    private final int[] numeros = new int[25];
    private int menor;
    private int mayor;

    public void encontrarMinimoMaximo() {
        Random rd = new Random();
        
        System.out.println("--- Punto 4: Buscar el menor y el mayor en 25 números ---");

        // Llenado del arreglo con números entre -50 y 50
        for (int i = 0; i < numeros.length; i++) {
            // Rango: rd.nextInt(max - min + 1) + min -> rd.nextInt(101) - 50
            numeros[i] = rd.nextInt(101) - 50;
        }

        calcularLimites();
        imprimirResultados();
    }

    private void calcularLimites() {
        
        menor = numeros[0];
        mayor = numeros[0];
        
        
        for (int i = 1; i < numeros.length; i++) {
            
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
            
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }
    }

    private void imprimirResultados() {
        System.out.println("Arreglo generado (5x5):");
        for (int i = 0; i < numeros.length; i++) {
            System.out.printf("[%4d] ", numeros[i]);
            if ((i + 1) % 5 == 0) {
                System.out.println();
            }
        }
        System.out.println("\n-------------------------------------------");
        System.out.println(">>> El número MENOR encontrado es: " + menor);
        System.out.println(">>> El número MAYOR encontrado es: " + mayor);
        System.out.println("-------------------------------------------\n");
    }
}