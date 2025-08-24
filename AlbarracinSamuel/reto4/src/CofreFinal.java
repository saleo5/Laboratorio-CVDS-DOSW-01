import java.util.*;
import java.util.stream.Collectors;

public class CofreFinal {

    public static Map<String, Integer> procesarCofre(Map<String, Integer> mapa, Map<String, Integer> tabla) {
        Map<String, Integer> combinado = new HashMap<>(mapa);
        combinado.putAll(tabla);


        return combinado.entrySet().stream()
                .collect(Collectors.toMap(
                        e -> e.getKey().toUpperCase(),
                        Map.Entry::getValue,
                        (v1, v2) -> v2,
                        TreeMap::new
                ));
    }

    public static void imprimirCofre(Map<String, Integer> mapaFinal) {
        mapaFinal.forEach((clave, valor) ->
                System.out.println("Clave: " + clave + " | Valor: " + valor));
    }
}
