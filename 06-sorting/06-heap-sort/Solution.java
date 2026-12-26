import java.util.Arrays;

public class Solution {
    public static int[] sortArray(int[] nums) {
        int n = nums.length;
        // 1. convierte el arreglo en un max-heap, de abajo hacia arriba
        for (int i = n / 2 - 1; i >= 0; i--) {
            hundir(nums, i, n);
        }
        // 2. manda el mayor al final y repara el heap que queda
        for (int fin = n - 1; fin > 0; fin--) {
            swap(nums, 0, fin);
            hundir(nums, 0, fin);
        }
        return nums;
    }

    private static void hundir(int[] nums, int i, int tamano) {
        while (true) {
            int mayor = i;
            int izq = 2 * i + 1, der = 2 * i + 2;
            if (izq < tamano && nums[izq] > nums[mayor]) mayor = izq;
            if (der < tamano && nums[der] > nums[mayor]) mayor = der;
            if (mayor == i) return;
            swap(nums, i, mayor);
            i = mayor;
        }
    }

    private static void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(sortArray(new int[]{5, 2, 3, 1})));
        System.out.println(Arrays.toString(sortArray(new int[]{5, 1, 1, 2, 0, 0})));
    }
}
