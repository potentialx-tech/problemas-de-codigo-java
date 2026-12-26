public class Solution {
    public int fibMemo(int n, int[] memo) {
        if (n < 2) return n;                    // caso base
        if (memo[n] != 0) return memo[n];       // ya calculado
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }

    public int fib(int n) {
        if (n < 2) return n;
        int anterior = 0, actual = 1;
        for (int i = 2; i <= n; i++) {
            int siguiente = anterior + actual;
            anterior = actual;
            actual = siguiente;
        }
        return actual;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int n : new int[]{2, 3, 4}) {
            System.out.println("n = " + n + " -> " + s.fib(n) + " (memo: " + s.fibMemo(n, new int[n + 1]) + ")");
        }
    }
}
