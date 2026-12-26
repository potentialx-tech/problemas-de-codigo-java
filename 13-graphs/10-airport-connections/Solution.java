import java.util.*;

public class Solution {
    public List<Integer> findSmallestSetOfVertices(
            int n, List<List<Integer>> edges) {
        boolean[] hasIncoming = new boolean[n];
        for (List<Integer> e : edges) {
            hasIncoming[e.get(1)] = true;
        }
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!hasIncoming[i]) result.add(i);
        }
        return result;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        var uno = aristas(0, 1, 0, 2, 2, 5, 3, 4, 4, 2);
        var dos = aristas(0, 1, 2, 1, 3, 1, 1, 4, 2, 4);
        System.out.println(s.findSmallestSetOfVertices(6, uno));
        System.out.println(s.findSmallestSetOfVertices(5, dos));
    }

    // Arma la lista de aristas a partir de pares de números.
    static List<List<Integer>> aristas(int... v) {
        List<List<Integer>> r = new ArrayList<>();
        for (int i = 0; i < v.length; i += 2)
            r.add(List.of(v[i], v[i + 1]));
        return r;
    }
}
