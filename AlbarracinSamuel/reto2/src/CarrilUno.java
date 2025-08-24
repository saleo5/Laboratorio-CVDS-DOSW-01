import java.util.List;

public class CarrilUno {

    public static Resultados procesar(List<Integer> numeros) {
        int maximo = numeros.stream().max(Integer::compareTo).orElseThrow();
        int cantidad = numeros.size();

        // Verificaciones con if ternario
        String esMultiploDe2 = (maximo % 2 == 0) ? "El máximo es múltiplo de 2" : "El máximo NO es múltiplo de 2";
        String cantidadPar = (cantidad % 2 == 0) ? "La cantidad es par" : "La cantidad NO es par";

        return new Resultados(maximo, -1, cantidad, esMultiploDe2 + " | " + cantidadPar);
    }
}
