package uvm;

import java.io.*;
import java.util.*;

public class TableroPuntajes {
    private static final String ARCHIVO = "puntajes.txt";

    public static void guardarScore(String jugador, int puntos) {
        try (PrintWriter out = new PrintWriter(new FileWriter(ARCHIVO, true))) {
            out.println(jugador + ":" + puntos);
        } catch (IOException e) {
            System.err.println("No se pudo guardar el puntaje: " + e.getMessage());
        }
    }

    public static String leerTop5() {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) return "Aún no hay récords registrados.\n¡Sé el primero en jugar!";

        List<String> registros = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.contains(":")) registros.add(linea);
            }
        } catch (IOException e) {
            return "Error al leer los puntajes.";
        }

        registros.sort((a, b) -> Integer.compare(
            Integer.parseInt(b.split(":")[1]),
            Integer.parseInt(a.split(":")[1])
        ));

        StringBuilder texto = new StringBuilder("=== TABLERO DE MEJORES PUNTAJES ===\n\n");
        for (int i = 0; i < Math.min(5, registros.size()); i++) {
            String[] datos = registros.get(i).split(":");
            texto.append(i + 1).append(". ").append(datos[0]).append("  —  ").append(datos[1]).append(" pts\n");
        }
        return texto.toString();
    }
}