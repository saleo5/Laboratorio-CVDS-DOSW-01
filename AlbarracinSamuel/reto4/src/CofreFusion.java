import java.util.*;

public class CofreFusion {

    public static Map<String, Integer> fusionar(Map<String, Integer> mapa, Map<String, Integer> tabla) {
        Map<String, Integer> resultado = new HashMap<>(mapa);
        resultado.putAll(tabla);
        return resultado;
    }
}
