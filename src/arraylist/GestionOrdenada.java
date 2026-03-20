
import java.util.ArrayList;
import java.util.Scanner;

public class GestionOrdenada {
    private final ArrayList<Integer> listaPares = new ArrayList<>();

    public void gestionarListaPares() {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("--- Punto 7: Manipulacion de arraylist ordenado ---");

        // Iniciar con los 20 primeros números pares
        for (int i = 1; i <= 20; i++) {
            listaPares.add(i * 2);
        }

        // Imprimir  ArrayList inicial
        System.out.println("Lista inicial (Pares): " + listaPares);

        System.out.print("\nIngrese un número para insertar en orden: ");
        int numeroAInsertar = sc.nextInt();
        insertarEnOrden(numeroAInsertar);
        System.out.println("Lista tras inserción: " + listaPares);

        System.out.print("\nIngrese el valor que desea eliminar de la lista: ");
        int valorABorrar = sc.nextInt();
        eliminarValor(valorABorrar);
        System.out.println("Lista final: " + listaPares);
        System.out.println("--------------------------------------------------\n");
    }

    private void insertarEnOrden(int num) {
        int posicion = 0;
        // posición donde el número de la lista sea mayor al nuevo
        while (posicion < listaPares.size() && listaPares.get(posicion) < num) {
            posicion++;
        }
        // método desplaza el resto automáticamente
        listaPares.add(posicion, num);
    }

    private void eliminarValor(int valor) {
        // Usamos Integer.valueOf para que Java busque el OBJETO con ese valor
        // y no intente borrar el índice 'valor'
        if (listaPares.remove(Integer.valueOf(valor))) {
            System.out.println("El valor " + valor + " fue eliminado con éxito.");
        } else {
            System.out.println("El valor " + valor + " no se encontró en la lista.");
        }
    }
}
