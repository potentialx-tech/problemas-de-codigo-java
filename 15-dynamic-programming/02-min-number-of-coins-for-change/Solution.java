import java.util.Arrays;

public class Solution {
    public static int coinChange(int[] coins, int amount) {
        // dp[m] = mínimo de monedas para formar m
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);  // hace de infinito
        dp[0] = 0;
        for (int m = 1; m <= amount; m++) {
            for (int coin : coins) {
                if (coin <= m) {
                    dp[m] = Math.min(dp[m], dp[m - coin] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        int[] coins = {1, 3, 4};
        System.out.println(coinChange(coins, 6));
        System.out.println(coinChange(new int[]{2}, 3));
    }
}
