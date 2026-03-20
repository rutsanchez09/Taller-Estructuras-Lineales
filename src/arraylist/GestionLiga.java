import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class GestionLiga {

    public void ejecutarAnalisisPartidos() {
        ArrayList<PartidoFutbol> partidosJugados = new ArrayList<>();
        File fichero = new File("PartidoLiga.txt"); 

        System.out.println("--- Punto 10: Analisis de liga ---");

        // Uso de try-with-resources para cerrar el Scanner automáticamente
        try (Scanner leerLinea = new Scanner(fichero)) {
            while (leerLinea.hasNextLine()) {
                String linea = leerLinea.nextLine();
                if (linea.trim().isEmpty()) continue; // Salta líneas vacías

                String[] datos = linea.split("::");
                
                PartidoFutbol p = new PartidoFutbol();
                p.setEquipoLocal(datos[0]);
                p.setEquipoVisitante(datos[1]);
                p.setGolLocal(Integer.parseInt(datos[2]));
                p.setGolVisitante(Integer.parseInt(datos[3]));
                
                partidosJugados.add(p);
            }
        } catch (Exception e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return;
        }

        
        int victBarca = 0;
        int victLocales = 0;

        System.out.println("\n--- Partidos donde el Visitante ganó ---");
        for (PartidoFutbol p : partidosJugados) {
            //  Ganadores visitantes
            if (p.getGolVisitante() > p.getGolLocal()) {
                System.out.println(" -> " + p.getEquipoVisitante() + " venció a " + p.getEquipoLocal());
            }

            //  Victorias del Barcelona (Local o Visitante)
            boolean ganoComoLocal = p.getEquipoLocal().equalsIgnoreCase("Barcelona") && p.getGolLocal() > p.getGolVisitante();
            boolean ganoComoVisitante = p.getEquipoVisitante().equalsIgnoreCase("Barcelona") && p.getGolVisitante() > p.getGolLocal();
            
            if (ganoComoLocal || ganoComoVisitante) {
                victBarca++;
            }

            // Victorias Locales totales
            if (p.getGolLocal() > p.getGolVisitante()) {
                victLocales++;
            }
        }

        System.out.println("\n--- Estadisticas ---");
        System.out.println("Total victorias del Barcelona: " + victBarca);
        System.out.println("Total victorias de equipos Locales: " + victLocales);

        // eliminamos los que NO sean empate
        partidosJugados.removeIf(p -> p.getGolLocal() != p.getGolVisitante());

        System.out.println("\n--- Lista final (Solo empates) ---");
        for (PartidoFutbol p : partidosJugados) {
            System.out.println(p);
        }
        System.out.println("----------------------------------\n");
    }
}