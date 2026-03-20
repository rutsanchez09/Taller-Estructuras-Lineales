package arreglos;

public class GestionPrimos {
    // Iniciar primeros 10 números primos
    private final int[] primos = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};

    public void imprimirPrimos() {
        System.out.println("--- Punto 1: Primeros 10 Números Primos ---");
        for (int i = 0; i < primos.length; i++) {
            System.out.print(primos[i] + (i < primos.length - 1 ? ", " : ""));
        }
        System.out.println("\n");
    }
}