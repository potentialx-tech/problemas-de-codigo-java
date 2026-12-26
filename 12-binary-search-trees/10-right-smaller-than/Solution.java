import java.util.*;

public class Solution {
    static final int DESPLAZA = 10001;

    public static List<Integer> countSmaller(int[] nums) {
        int[] arbol = new int[2 * DESPLAZA + 1];
        Integer[] resultado = new Integer[nums.length];
        for (int i = nums.length - 1; i >= 0; i--) {
            int pos = nums[i] + DESPLAZA;
            resultado[i] = cuenta(arbol, pos - 1);
            agrega(arbol, pos);
        }
        return Arrays.asList(resultado);
    }

    static int cuenta(int[] arbol, int pos) {
        int total = 0;
        for (; pos > 0; pos -= pos & -pos) {
            total += arbol[pos];
        }
        return total;
    }

    static void agrega(int[] arbol, int pos) {
        for (; pos < arbol.length; pos += pos & -pos) {
            arbol[pos]++;
        }
    }

    public static void main(String[] args) {
        System.out.println(countSmaller(new int[] {5, 2, 6, 1}));
        System.out.println(countSmaller(new int[] {-1}));
        System.out.println(countSmaller(new int[] {-1, -1}));
    }
}
