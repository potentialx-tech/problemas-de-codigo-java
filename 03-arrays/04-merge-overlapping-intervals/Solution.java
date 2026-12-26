import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Solution {
    public static int[][] merge(int[][] intervals) {
        // ordenar por inicio
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        List<int[]> res = new ArrayList<>();
        int[] ultimo = null;
        for (int[] actual : intervals) {
            if (ultimo != null && actual[0] <= ultimo[1]) {
                // se enciman: estiramos el final
                ultimo[1] = Math.max(ultimo[1], actual[1]);
            } else {
                // bloque nuevo
                ultimo = actual;
                res.add(ultimo);
            }
        }
        return res.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        System.out.println(Arrays.deepToString(merge(intervals)));
    }
}
