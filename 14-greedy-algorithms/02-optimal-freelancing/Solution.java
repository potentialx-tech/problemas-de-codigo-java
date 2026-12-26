import java.util.Arrays;

public class Solution {
    private static final int DAYS = 7;

    // jobs[i] = {deadline, payment}
    public int optimalFreelancing(int[][] jobs) {
        int[][] sorted = jobs.clone();
        // mayor pago primero
        Arrays.sort(sorted, (a, b) -> b[1] - a[1]);
        boolean[] taken = new boolean[DAYS];
        int profit = 0;
        for (int[] job : sorted) {
            int last = Math.min(job[0], DAYS);
            for (int day = last - 1; day >= 0; day--) {
                if (!taken[day]) {
                    taken[day] = true;
                    profit += job[1];
                    break;
                }
            }
        }
        return profit;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] a = {{1, 5}, {1, 3}, {2, 4}};
        int[][] b = {{2, 10}, {2, 8}, {1, 9}, {3, 1}};
        int[][] c = {{10, 1}, {10, 2}, {10, 3}, {10, 4},
                     {10, 5}, {10, 6}, {10, 7}, {10, 8}};
        System.out.println(s.optimalFreelancing(a));
        System.out.println(s.optimalFreelancing(b));
        System.out.println(s.optimalFreelancing(c));
    }
}
