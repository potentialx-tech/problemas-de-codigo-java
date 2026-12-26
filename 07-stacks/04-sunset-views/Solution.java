import java.util.Arrays;

public class Solution {
    public static int[] findBuildings(int[] heights) {
        // pila de índices con alturas estrictamente decrecientes
        int[] pila = new int[heights.length];
        int tope = 0;
        for (int i = 0; i < heights.length; i++) {
            // tapa el mar a los que no son más altos que él
            while (tope > 0 && heights[pila[tope - 1]] <= heights[i]) {
                tope--;
            }
            pila[tope++] = i;
        }
        return Arrays.copyOf(pila, tope);
    }

    public static void main(String[] args) {
        int[][] casos = {{4, 2, 3, 1}, {4, 3, 2, 1}, {1, 3, 2, 4}};
        for (int[] h : casos)
            System.out.println(Arrays.toString(findBuildings(h)));
    }
}
