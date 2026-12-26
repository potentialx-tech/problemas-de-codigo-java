import java.util.ArrayDeque;
import java.util.Deque;

public class Solution {
    public static int largestRectangleArea(int[] heights) {
        int n = heights.length;
        // índices con alturas crecientes de abajo hacia arriba
        Deque<Integer> pila = new ArrayDeque<>();
        int mejor = 0;
        for (int i = 0; i <= n; i++) {
            // altura cero al final: vacía la pila
            int actual = (i == n) ? 0 : heights[i];
            while (!pila.isEmpty() && heights[pila.peek()] >= actual) {
                int alto = heights[pila.pop()];
                int izquierda = pila.isEmpty() ? -1 : pila.peek();
                int ancho = i - izquierda - 1;
                mejor = Math.max(mejor, alto * ancho);
            }
            pila.push(i);
        }
        return mejor;
    }

    public static void main(String[] args) {
        int[] a = {2, 1, 5, 6, 2, 3};
        int[] b = {2, 4};
        System.out.println(largestRectangleArea(a));
        System.out.println(largestRectangleArea(b));
    }
}
