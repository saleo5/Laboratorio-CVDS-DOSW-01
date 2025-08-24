import java.util.List;

public class FusionFinal {

    public static String fusionar(List<Integer> lista1, List<Integer> lista2) {
        Resultados carrilUno = CarrilUno.procesar(lista1);
        Resultados carrilDos = CarrilDos.procesar(lista2);

        return "Resultados FINALES:\n" +
                "Lista 1 -> " + carrilUno + "\n" +
                "Lista 2 -> " + carrilDos;
    }
}
