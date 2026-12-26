import java.util.Arrays;

public class Solution {
    public int tandemBicycle(int[] red, int[] blue, boolean fastest) {
        Arrays.sort(red);
        Arrays.sort(blue);
        int n = red.length;
        int total = 0;
        for (int i = 0; i < n; i++) {
            // máxima: extremos opuestos; mínima: misma posición
            int b = fastest ? blue[n - 1 - i] : blue[i];
            total += Math.max(red[i], b);
        }
        return total;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.tandemBicycle(new int[]{1, 4}, new int[]{2, 3}, true));
        System.out.println(s.tandemBicycle(new int[]{3, 6, 1}, new int[]{5, 2, 4}, true));
        System.out.println(s.tandemBicycle(new int[]{3, 6, 1}, new int[]{5, 2, 4}, false));
    }
}
