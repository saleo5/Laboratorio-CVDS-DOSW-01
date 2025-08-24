import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class EcoFusion {

    public static String ecoFusionado(String mensaje) {
        String repetido = IntStream.range(0, 3)
                .mapToObj(i -> mensaje)
                .collect(Collectors.joining(" "));

        StringBuffer sb = new StringBuffer(repetido);
        return sb.reverse().toString();
    }
}
