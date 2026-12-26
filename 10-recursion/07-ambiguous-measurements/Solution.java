import java.util.HashMap;
import java.util.Map;

public class Solution {
    public boolean ambiguousMeasurements(int[][] cups,
                                         int low, int high) {
        return canMeasure(cups, low, high, new HashMap<>());
    }

    private boolean canMeasure(int[][] cups, int low, int high,
                               Map<String, Boolean> memo) {
        String key = low + ":" + high;
        if (memo.containsKey(key)) return memo.get(key);
        if (low <= 0 && high <= 0) return false;

        boolean result = false;
        for (int[] cup : cups) {
            if (low <= cup[0] && cup[1] <= high) {   // cabe completa
                result = true;
                break;
            }
            int newLow = Math.max(0, low - cup[0]);
            int newHigh = Math.max(0, high - cup[1]);   // peor caso
            if (canMeasure(cups, newLow, newHigh, memo)) {
                result = true;
                break;
            }
        }
        memo.put(key, result);
        return result;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] a = {{50, 60}, {100, 120}};
        int[][] b = {{50, 65}}, c = {{15, 22}};
        System.out.println(s.ambiguousMeasurements(a, 130, 180));
        System.out.println(s.ambiguousMeasurements(b, 100, 120));
        System.out.println(s.ambiguousMeasurements(c, 30, 45));
    }

}
