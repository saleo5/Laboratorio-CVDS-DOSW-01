import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Arena {
    public static Set<Integer> unirBatallas(Set<Integer> hashSet, Set<Integer> treeSet) {
        return Stream.concat(hashSet.stream(), treeSet.stream())
                .collect(Collectors.toCollection(TreeSet::new));
    }

    public static void imprimirResultados(Set<Integer> arena) {
        arena.forEach(n -> System.out.println("Número en arena: " + n));
    }
}
