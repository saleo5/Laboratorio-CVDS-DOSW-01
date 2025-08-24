import java.util.Set;

public class MainReto5 {
    public static void main(String[] args) {
        Set<Integer> hashSet = HashSetBattle.generarHashSet(10, 30);
        Set<Integer> treeSet = TreeSetBattle.generarTreeSet(10, 30);
        Set<Integer> arenaFinal = Arena.unirBatallas(hashSet, treeSet);
        Arena.imprimirResultados(arenaFinal);
    }
}
