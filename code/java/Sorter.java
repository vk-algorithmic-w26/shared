import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class Sorter {

    public Sorter(int numIntegers, int minValueInclusive, int maxValueExclusive) {
        Random rand = new Random();
        this.items = new ArrayList<Integer>(numIntegers);
        for (int i = 0; i < numIntegers; i++) {
            this.items.add(rand.nextInt(maxValueExclusive - minValueInclusive) + minValueInclusive);
        }
        this.minValueInclusive = minValueInclusive;
        this.maxValueExclusive = maxValueExclusive;
    }

    /**
     * Solves the sorting problem by examining each permutation of items until one
     * is in sorted order.
     */
    public List<Integer> permutationSort() {
        Permuter<Integer> permuter = new Permuter<>();
        for (List<Integer> permutation : permuter.generateAllPermutations(items)) {
            boolean isSorted = true;
            for (int i = 1; i < permutation.size(); i++) {
                if (permutation.get(i - 1) > permutation.get(i)) {
                    isSorted = false;
                    break;
                }
            }
            if (isSorted) {
                return permutation;
            }
        }
        throw new IllegalStateException("No permutation was sorted!");
    }

    /**
     * Solves the sorting problem by using insertion sort.
     */
    public List<Integer> insertionSort() {
        ArrayList<Integer> copy = new ArrayList<>(items);
        for (int i = 1; i < copy.size(); i++) {
            int itemToInsert = copy.get(i);
            int j = i - 1;
            for (; j >= 0; j--) {
                int sortedItem = copy.get(j);
                if (sortedItem > itemToInsert) {
                    copy.set(j + 1, sortedItem);
                    copy.set(j, itemToInsert);
                } else {
                    break;
                }
            }
        }
        return copy;
    }

    /**
     * Solves the sorting problem by using Java's built-in sort. Which in turn uses
     * merge sort and insertion sort for small lists.
     */
    public List<Integer> javaSort() {
        ArrayList<Integer> copy = new ArrayList<>(items);
        Collections.sort(copy);
        return copy;
    }

    public List<Integer> countingSort() {
        int[] counter = new int[maxValueExclusive - minValueInclusive];
        for (int value : items) {
            counter[value - minValueInclusive]++;
        }
        ArrayList<Integer> result = new ArrayList<>(items.size());
        for (int i = 0; i < counter.length; i++) {
            for (int j = 0; j < counter[i]; j++) {
                result.add(i + minValueInclusive);
            }
        }
        return result;
    }

    private final ArrayList<Integer> items;
    private final int minValueInclusive;
    private final int maxValueExclusive;

    public static void main(String[] args) {
        int minValueInclusive = 0;
        int maxValueExclusive = 1000;
        for (int n = 10; n <= 10_000_000; n *= 10) {
            StringBuilder sb = new StringBuilder();
            sb.append("| " + n + " |");
            Sorter sorter = new Sorter(n, minValueInclusive, maxValueExclusive);
            long startMillis;
            long elapsedMillis;

            if (n < 11) {
                startMillis = System.currentTimeMillis();
                sorter.permutationSort();
                elapsedMillis = System.currentTimeMillis() - startMillis;
                sb.append(" " + elapsedMillis + " |");
            } else {
                sb.append(" - |");
            }

            if (n < 100_001) {
                startMillis = System.currentTimeMillis();
                sorter.insertionSort();
                elapsedMillis = System.currentTimeMillis() - startMillis;
                sb.append(" " + elapsedMillis + " |");
            } else {
                sb.append(" - |");
            }

            if (n < 10_000_001) {
                startMillis = System.currentTimeMillis();
                sorter.javaSort();
                elapsedMillis = System.currentTimeMillis() - startMillis;
                sb.append(" " + elapsedMillis + " |");
            } else {
                sb.append(" - |");
            }

            if (n < 10_000_001) {
                startMillis = System.currentTimeMillis();
                sorter.countingSort();
                elapsedMillis = System.currentTimeMillis() - startMillis;
                sb.append(" " + elapsedMillis + " |");
            } else {
                sb.append(" - |");
            }

            System.out.println(sb.toString());
            sb.setLength(0);
        }
    }
}
