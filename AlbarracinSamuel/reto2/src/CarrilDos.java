import java.util.List;

public class CarrilDos {

    public static Resultados procesar(List<Integer> numeros) {
        int minimo = numeros.stream().min(Integer::compareTo).orElseThrow();
        int cantidad = numeros.size();

        // Verificaciones con if ternario
        String esDivisorDe2 = (2 % minimo == 0) ? "El mínimo es divisor de 2" : "El mínimo NO es divisor de 2";
        String cantidadImpar = (cantidad % 2 != 0) ? "La cantidad es impar" : "La cantidad NO es impar";

        return new Resultados(-1, minimo, cantidad, esDivisorDe2 + " | " + cantidadImpar);
    }
}
