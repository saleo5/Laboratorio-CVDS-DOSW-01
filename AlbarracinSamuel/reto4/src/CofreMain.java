import java.util.*;

public class CofreMain {
    public static void main(String[] args) {
        List<Map.Entry<String, Integer>> entradasMapa = List.of(
                Map.entry("oro", 5),
                Map.entry("plata", 3),
                Map.entry("oro", 7),
                Map.entry("diamante", 10)
        );

        // parte para lo del Hashtable
        List<Map.Entry<String, Integer>> entradasTabla = List.of(
                Map.entry("plata", 8),
                Map.entry("rubí", 4),
                Map.entry("oro", 12),
                Map.entry("esmeralda", 6)
        );

        Map<String, Integer> mapa = CofreHashMap.crearMapa(entradasMapa);
        Map<String, Integer> tabla = CofreHashTable.crearMapa(entradasTabla);

        Map<String, Integer> fusionado = CofreFusion.fusionar(mapa, tabla);
        System.out.println("Fusionado (simple): " + fusionado);

        Map<String, Integer> resultadoFinal = CofreFinal.procesarCofre(mapa, tabla);
        System.out.println("\nCofre final ordenado:");
        CofreFinal.imprimirCofre(resultadoFinal);
    }
}
