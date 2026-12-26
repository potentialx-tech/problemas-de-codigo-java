import java.util.Arrays;

public class Solution {
    public static void sortColors(int[] nums) {
        int bajo = 0, medio = 0, alto = nums.length - 1;
        // [0, bajo) son ceros, [bajo, medio) unos, (alto, fin] doses
        while (medio <= alto) {
            if (nums[medio] == 0) {
                swap(nums, bajo, medio);
                bajo++;
                medio++;
            } else if (nums[medio] == 1) {
                medio++;
            } else {
                swap(nums, medio, alto);
                alto--;
            }
        }
    }

    private static void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }

    public static void main(String[] args) {
        int[] a = {2, 0, 2, 1, 1, 0};
        sortColors(a);
        System.out.println(Arrays.toString(a));
        int[] b = {2, 0, 1};
        sortColors(b);
        System.out.println(Arrays.toString(b));
    }
}
