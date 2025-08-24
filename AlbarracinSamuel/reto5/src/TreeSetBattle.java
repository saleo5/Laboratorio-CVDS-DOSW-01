import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class TreeSetBattle {
    public static Set<Integer> generarTreeSet(int cantidad, int limite) {
        Random random = new Random();
        Set<Integer> conjunto = new TreeSet<>();
        for (int i = 0; i < cantidad; i++) {
            conjunto.add(random.nextInt(limite) + 1);
        }
        return conjunto.stream()
                .filter(n -> n % 5 != 0)
                .collect(Collectors.toCollection(TreeSet::new));
    }
}
