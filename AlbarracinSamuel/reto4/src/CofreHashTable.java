import java.util.*;

public class CofreHashTable {

    public static Map<String, Integer> crearMapa(List<Map.Entry<String, Integer>> entradas) {
        Map<String, Integer> tabla = new Hashtable<>();
        for (Map.Entry<String, Integer> entrada : entradas) {
            tabla.putIfAbsent(entrada.getKey(), entrada.getValue());
        }
        return tabla;
    }
}
