import java.util.Arrays;
import java.util.Random;

public class Solution {
    private static final Random RANDOM = new Random();

    public static int[] sortArray(int[] nums) {
        quickSort(nums, 0, nums.length - 1);
        return nums;
    }

    private static void quickSort(int[] nums, int inicio, int fin) {
        if (inicio >= fin) return;
        // pivote al azar: ningún acomodo de entrada es siempre el peor
        int pivote = nums[inicio + RANDOM.nextInt(fin - inicio + 1)];
        int menor = inicio, i = inicio, mayor = fin;
        while (i <= mayor) {
            if (nums[i] < pivote) {
                swap(nums, menor++, i++);
            } else if (nums[i] > pivote) {
                swap(nums, i, mayor--);
            } else {
                i++;
            }
        }
        // los iguales al pivote ya quedaron en su lugar
        quickSort(nums, inicio, menor - 1);
        quickSort(nums, mayor + 1, fin);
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
