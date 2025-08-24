import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class HashSetBattle {
    public static Set<Integer> generarHashSet(int cantidad, int limite) {
        Random random = new Random();
        Set<Integer> conjunto = new HashSet<>();
        for (int i = 0; i < cantidad; i++) {
            conjunto.add(random.nextInt(limite) + 1);
        }
        return conjunto.stream()
                .filter(n -> n % 3 != 0)
                .collect(java.util.stream.Collectors.toSet());
    }
}
