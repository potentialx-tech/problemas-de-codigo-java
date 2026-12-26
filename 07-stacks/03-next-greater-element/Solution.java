import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class Solution {
    public static int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] respuesta = new int[n];
        Arrays.fill(respuesta, -1);
        // índices que todavía esperan a su mayor siguiente
        Deque<Integer> pila = new ArrayDeque<>();
        for (int k = 0; k < 2 * n; k++) {
            int i = k % n;  // dos vueltas para simular el círculo
            while (!pila.isEmpty() && nums[pila.peek()] < nums[i]) {
                respuesta[pila.pop()] = nums[i];
            }
            if (k < n) pila.push(i);
        }
        return respuesta;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 1};
        int[] b = {1, 2, 3, 4, 3};
        System.out.println(Arrays.toString(nextGreaterElements(a)));
        System.out.println(Arrays.toString(nextGreaterElements(b)));
    }
}
