import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class EcoBuilder {

    public static String ecoTresVeces(String mensaje) {
        StringBuilder sb = new StringBuilder();
        String repetido = IntStream.range(0, 3)
                .mapToObj(i -> mensaje)
                .collect(Collectors.joining(" "));
        sb.append(repetido);
        return sb.toString();
    }
}
