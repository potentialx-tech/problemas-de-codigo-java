import java.util.Arrays;

public class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length;
        // todos reciben por lo menos uno
        int[] candies = new int[n];
        Arrays.fill(candies, 1);
        // izquierda a derecha: vecino izquierdo
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }
        }
        // derecha a izquierda: vecino derecho
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
        }
        int total = 0;
        for (int c : candies) {
            total += c;
        }
        return total;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.candy(new int[]{1, 0, 2}));
        System.out.println(s.candy(new int[]{1, 2, 2}));
        System.out.println(s.candy(new int[]{1, 3, 4, 5, 2}));
    }
}
