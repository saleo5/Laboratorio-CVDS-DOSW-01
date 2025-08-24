import java.util.Arrays;
import java.util.List;

public class CarreraParalela {
    public static void main(String[] args) {
        List<Integer> listaCarril1 = Arrays.asList(5, 12, 3, 19, 8);
        List<Integer> listaCarril2 = Arrays.asList(7, 2, 14, 1, 9);
        String resultadoFinal = FusionFinal.fusionar(listaCarril1, listaCarril2);
        System.out.println(resultadoFinal);
    }
}
