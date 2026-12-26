import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    public List<List<Integer>> taskAssignment(int k, int[] tasks) {
        Integer[] idx = new Integer[tasks.length];
        for (int i = 0; i < tasks.length; i++) idx[i] = i;
        // índices ordenados por duración
        Arrays.sort(idx, (a, b) -> Integer.compare(tasks[a], tasks[b]));

        List<List<Integer>> pairs = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            int shortest = idx[i];
            int longest = idx[tasks.length - 1 - i];   // la más larga
            pairs.add(List.of(shortest, longest));
        }
        return pairs;
    }

    static int finishTime(List<List<Integer>> pairs, int[] tasks) {
        int max = 0;
        for (List<Integer> p : pairs)
            max = Math.max(max, tasks[p.get(0)] + tasks[p.get(1)]);
        return max;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] ej = {{3, 5, 2, 3}, {3, 5, 4, 2, 4, 6}, {4, 7}};
        int[] ks = {2, 3, 1};
        for (int e = 0; e < ej.length; e++) {
            List<List<Integer>> r = s.taskAssignment(ks[e], ej[e]);
            System.out.println(r + " termina en " + finishTime(r, ej[e]));
        }
    }
}
