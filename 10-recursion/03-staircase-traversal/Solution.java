public class Solution {
    public static int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }
        int dosAtras = 1;  // escalón 1
        int unoAtras = 2;  // escalón 2
        for (int i = 3; i <= n; i++) {
            int actual = unoAtras + dosAtras;
            dosAtras = unoAtras;
            unoAtras = actual;
        }
        return unoAtras;
    }

    public static void main(String[] args) {
        System.out.println(climbStairs(5));
        System.out.println(climbStairs(45));
    }
}
