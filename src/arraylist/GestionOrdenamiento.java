import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class GestionOrdenamiento {
    private final ArrayList<Integer> listaPrincipal = new ArrayList<>();
    private final ArrayList<Integer> listaPares = new ArrayList<>();
    private final ArrayList<Integer> listaImpares = new ArrayList<>();

    public void ejecutarOrdenamientoYClasificacion() {
        generarDatos();
        
        System.out.println("-- Punto 9: Ordenamiento y clasificacion --");
        System.out.println("Lista Original: " + listaPrincipal);

        // Ordenar de menor a mayor y de mayor a menor
        procesarOrdenamientos();

        // Separar en  pares e impares
        clasificarPorParidad();
        
        imprimirResultadosFinales();
    }

    // 20 números aleatorios entre 1 y 100
    private void generarDatos() {
        Random rd = new Random();
        for (int i = 0; i < 20; i++) {
            listaPrincipal.add(rd.nextInt(100) + 1);
        }
    }

    
    private void procesarOrdenamientos() {
        // Orden Natural (Ascendente: Menor a Mayor)
        Collections.sort(listaPrincipal);
        System.out.println("Ordenada (Menor a Mayor): " + listaPrincipal);

        // Orden Inverso (Descendente: Mayor a Menor)
        Collections.sort(listaPrincipal, Collections.reverseOrder());
        System.out.println("Ordenada (Mayor a Menor): " + listaPrincipal);
    }

    // Clasificación en nuevas listas
    private void clasificarPorParidad() {
        for (int num : listaPrincipal) {
            if (num % 2 == 0) {
                listaPares.add(num);
            } else {
                listaImpares.add(num);
            }
        }
    }

    // Mostrar todas las listas generadas
    private void imprimirResultadosFinales() {
        System.out.println("\n--- Listas generadas por categoria ---");
        System.out.println("Lista de Números PARES:   " + listaPares);
        System.out.println("Lista de Números IMPARES: " + listaImpares);
        System.out.println("-------------------------------------------\n");
    }
}
