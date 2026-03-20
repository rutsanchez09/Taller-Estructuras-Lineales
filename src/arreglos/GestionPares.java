package arreglos;

public class GestionPares {
    private int[] pares;

    public GestionPares() {
        this.pares = new int[100];
    }

    public void generarPares() {
        for (int i = 0; i < 100; i++) {
            // El primer par es 2, el segundo 4, etc.
            pares[i] = (i + 1) * 2;
        }
    }

    public void imprimirPares() {
        generarPares();
        System.out.println("--- Punto 2: 100 Primeros Números Pares ---");
        imprimirEnUnaLinea();
        imprimirEnDiezLineas();
        System.out.println();
    }

    // Una línea
    private void imprimirEnUnaLinea() {
        System.out.println("Impresión en una sola línea:");
        for (int n : pares) {
            System.out.print(n + " ");
        }
        System.out.println("\n");
    }

    // 10 líneas indicando el número de línea
    private void imprimirEnDiezLineas() {
        System.out.println("Impresión en 10 líneas:");
        for (int i = 0; i < pares.length; i++) {
            System.out.print(pares[i] + "\t"); 
            
            // Cada 10 elementos (0-9, 10-19, etc.) saltamos de línea
            if ((i + 1) % 10 == 0) {
                int numLinea = (i / 10) + 1;
                System.out.println(" [Línea " + numLinea + "]");
            }
        }
    }
}