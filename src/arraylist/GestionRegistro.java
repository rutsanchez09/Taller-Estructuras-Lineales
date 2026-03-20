import java.util.ArrayList;
import java.util.Random;

public class GestionRegistro {
    private final ArrayList<Integer> listaNumeros = new ArrayList<>();
    private int sumaTotal = 0;
    private double mediaAritmetica = 0.0;

    
    public void registrarHastaDiez() {
        generarDatosHastaDiez();
        procesarEstadisticas();
        imprimirResultados();
    }

    private void generarDatosHastaDiez() {
        Random rd = new Random();
        int numeroLeido;
        
        System.out.println("--- Punto 6: Registro dinamico (ArrayList) ---");
        System.out.println("Generando números [-10, 10] hasta leer un 10...");

        do {
            numeroLeido = rd.nextInt(21) - 10;
            listaNumeros.add(numeroLeido);
        } while (numeroLeido != 10);
    }

    private void procesarEstadisticas() {
        if (listaNumeros.isEmpty()) return;

        for (int num : listaNumeros) {
            sumaTotal += num;
        }
        mediaAritmetica = (double) sumaTotal / listaNumeros.size();
    }

    private void imprimirResultados() {
        System.out.println("\n--- Resultados ---");
        System.out.println("Números leídos: " + listaNumeros);
        System.out.println("Total elementos: " + listaNumeros.size());
        System.out.println("Suma total: " + sumaTotal);
        System.out.printf("Media aritmética: %.2f%n", mediaAritmetica);
        System.out.println("------------------\n");
    }
}