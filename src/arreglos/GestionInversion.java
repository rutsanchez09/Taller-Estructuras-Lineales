package arreglos;

import java.util.Random;

public class GestionInversion {
    private final int[] originales = new int[20];
    private final int[] invertidos = new int[20];

    public void invertirArreglo() {
        Random rd = new Random();
        System.out.println("--- Punto 5: Invertir Dígitos ---");

        for (int i = 0; i < originales.length; i++) {
            originales[i] = rd.nextInt(900) + 10; // Números de 10 a 910
            invertidos[i] = realizarInversion(originales[i]);
        }
        imprimir();
    }

    private int realizarInversion(int num) {
        int invertido = 0;
        while (num != 0) {
            invertido = (invertido * 10) + (num % 10);
            num /= 10;
        }
        return invertido;
    }

    private void imprimir() {
        System.out.printf("%-10s | %-10s%n", "Original", "Invertido");
        for (int i = 0; i < originales.length; i++) {
            System.out.printf("%-10d | %-10d%n", originales[i], invertidos[i]);
        }
        System.out.println();
    }
}