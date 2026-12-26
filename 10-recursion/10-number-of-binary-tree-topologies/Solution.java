public class Solution {
    public int numberOfBinaryTreeTopologies(int n) {
        int[] memo = new int[n + 1];
        memo[0] = 1;   // caso base: árbol vacío
        return topologies(n, memo);
    }

    private int topologies(int n, int[] memo) {
        if (memo[n] != 0) return memo[n];
        int total = 0;
        for (int left = 0; left < n; left++) {
            int right = n - 1 - left;
            total += topologies(left, memo) * topologies(right, memo);
        }
        memo[n] = total;
        return total;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.numberOfBinaryTreeTopologies(1));
        System.out.println(s.numberOfBinaryTreeTopologies(3));
        System.out.println(s.numberOfBinaryTreeTopologies(4));
    }
}
