public class Solution {
    public int validStartingCity(int[] distances, int[] fuel, int mpg) {
        long milesRemaining = 0;
        int candidate = 0;
        long minMiles = 0;
        for (int city = 1; city < distances.length; city++) {
            milesRemaining += (long) fuel[city - 1] * mpg
                    - distances[city - 1];
            if (milesRemaining < minMiles) {   // nuevo punto más bajo
                minMiles = milesRemaining;
                candidate = city;
            }
        }
        return candidate;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] dist = {{30, 20, 10}, {10, 40, 10}, {20, 30, 10}};
        int[][] fuel = {{1, 3, 2}, {5, 0, 1}, {1, 0, 5}};
        for (int i = 0; i < dist.length; i++) {
            System.out.println(s.validStartingCity(dist[i], fuel[i], 10));
        }
    }
}
