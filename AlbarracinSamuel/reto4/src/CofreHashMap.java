import java.util.*;

public class CofreHashMap {

    public static Map<String, Integer> crearMapa(List<Map.Entry<String, Integer>> entradas) {
        Map<String, Integer> mapa = new HashMap<>();
        for (Map.Entry<String, Integer> entrada : entradas) {
            // Solo agrega si NO existe la clave
            mapa.putIfAbsent(entrada.getKey(), entrada.getValue());
        }
        return mapa;
    }
}
