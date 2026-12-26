import java.util.Arrays;

public class Solution {
    public static int[] sortArray(int[] nums) {
        int[] aux = new int[nums.length];
        mergeSort(nums, aux, 0, nums.length - 1);
        return nums;
    }

    private static void mergeSort(int[] nums, int[] aux, int inicio, int fin) {
        if (inicio >= fin) return;
        int mitad = (inicio + fin) / 2;
        mergeSort(nums, aux, inicio, mitad);
        mergeSort(nums, aux, mitad + 1, fin);
        merge(nums, aux, inicio, mitad, fin);
    }

    private static void merge(int[] nums, int[] aux, int inicio, int mitad, int fin) {
        for (int k = inicio; k <= fin; k++) aux[k] = nums[k];
        int i = inicio, j = mitad + 1;
        for (int k = inicio; k <= fin; k++) {
            if (i > mitad) nums[k] = aux[j++];
            else if (j > fin) nums[k] = aux[i++];
            else if (aux[i] <= aux[j]) nums[k] = aux[i++];  // <= lo hace estable
            else nums[k] = aux[j++];
        }
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(sortArray(new int[]{5, 2, 3, 1})));
        System.out.println(Arrays.toString(sortArray(new int[]{5, 1, 1, 2, 0, 0})));
    }
}
