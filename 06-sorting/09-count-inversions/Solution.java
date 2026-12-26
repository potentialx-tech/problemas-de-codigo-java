public class Solution {
    public static int reversePairs(int[] nums) {
        return contar(nums, new int[nums.length], 0, nums.length - 1);
    }

    private static int contar(int[] nums, int[] aux, int inicio, int fin) {
        if (inicio >= fin) return 0;
        int mitad = (inicio + fin) / 2;
        int total = contar(nums, aux, inicio, mitad) + contar(nums, aux, mitad + 1, fin);

        // las dos mitades ya están ordenadas: contamos las parejas cruzadas
        int j = mitad + 1;
        for (int i = inicio; i <= mitad; i++) {
            while (j <= fin && (long) nums[i] > 2L * nums[j]) j++;
            total += j - (mitad + 1);
        }

        // mezcla normal de merge sort
        for (int k = inicio; k <= fin; k++) aux[k] = nums[k];
        int a = inicio, b = mitad + 1;
        for (int k = inicio; k <= fin; k++) {
            if (a > mitad) nums[k] = aux[b++];
            else if (b > fin) nums[k] = aux[a++];
            else if (aux[a] <= aux[b]) nums[k] = aux[a++];
            else nums[k] = aux[b++];
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(reversePairs(new int[]{1, 3, 2, 3, 1}));
        System.out.println(reversePairs(new int[]{2, 4, 3, 5, 1}));
    }
}
