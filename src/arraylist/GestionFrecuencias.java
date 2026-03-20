
import java.util.ArrayList;
import java.util.Random;

public class GestionFrecuencias {
    private final ArrayList<Integer> listaNumeros = new ArrayList<>();
    
    private final int[] frecuencias = new int[21];

    public void analizarFrecuencias() {
        generarDatos();
        contarApariciones();
        imprimirTablaYMaximo();
    }

    //  100 números aleatorios entre 1 y 20
    private void generarDatos() {
        Random rd = new Random();
        for (int i = 0; i < 100; i++) {
            listaNumeros.add(rd.nextInt(20) + 1);
        }
    }

    // cuántas veces aparece cada número
    private void contarApariciones() {
        for (int num : listaNumeros) {
            // índice del arreglo de frecuencias
            frecuencias[num]++;
        }
    }

    // Tabla de frecuencia y el más repetido
    private void imprimirTablaYMaximo() {
        System.out.println("=== Punto 8: Análisis de frecuencias (N=100) ---");
        System.out.printf("%-10s | %-12s%n", "Número", "Frecuencia");
        System.out.println("-----------|--------------");

        int maxFrecuencia = -1;
        int moda = 0;

        for (int i = 1; i <= 20; i++) {
            System.out.printf("   %-7d |      %-8d%n", i, frecuencias[i]);
            
            // Número con mayor frecuencia
            if (frecuencias[i] > maxFrecuencia) {
                maxFrecuencia = frecuencias[i];
                moda = i;
            }
        }

        System.out.println("-----------|--------------");
        System.out.println(">>> Resultado <<<");
        System.out.println("El número que más se repite es el [" + moda + "]");
        System.out.println("Apareció un total de " + maxFrecuencia + " veces.");
        System.out.println("----------------------------------------------\n");
    }
}