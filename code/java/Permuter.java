import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Class to compute all possible unique permutations of items of type T. */
public class Permuter<T> {

    /**
     * Returns all possible unique permutations of items.
     */
    public Set<List<T>> generateAllPermutations(List<T> items) {
        // TODO: implement this.
        if (items.size() == 0) {
            return Set.of();
        }
        if (items.size() == 1) {
            return Set.of(List.of(items.get(0)));
        }
        Set<List<T>> result = new HashSet<>();
        T first = items.get(0);
        List<T> tail = items.subList(1, items.size());
        Set<List<T>> permutationsOfTail = generateAllPermutations(tail);
        for (List<T> permutation : permutationsOfTail) {
            for (int i = 0; i <= permutation.size(); i++) {
                List<T> copy = new ArrayList<>(permutation);
                copy.add(i, first);
                result.add(copy);
            }
        }
        return result;
    }
}
