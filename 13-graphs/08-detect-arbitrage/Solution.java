import java.util.*;

public class Solution {
    public int findCheapestPrice(int n, int[][] flights,
                                 int src, int dst, int k) {
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        for (int[] f : flights) graph.get(f[0]).add(new int[]{f[1], f[2]});
        int[] best = new int[n];
        Arrays.fill(best, Integer.MAX_VALUE);
        best[src] = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(src);

        for (int level = 0; level <= k && !queue.isEmpty(); level++) {
            int[] next = best.clone();
            boolean[] queued = new boolean[n];
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int city = queue.poll();
                for (int[] edge : graph.get(city)) {
                    int to = edge[0];
                    int cost = best[city] + edge[1];
                    if (cost < next[to]) {
                        next[to] = cost;
                        if (!queued[to]) {
                            queued[to] = true;
                            queue.add(to);
                        }
                    }
                }
            }
            best = next;
        }
        return best[dst] == Integer.MAX_VALUE ? -1 : best[dst];
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] uno = {{0, 1, 100}, {1, 2, 100}, {2, 0, 100},
                       {1, 3, 600}, {2, 3, 200}};
        int[][] dos = {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}};
        System.out.println(s.findCheapestPrice(4, uno, 0, 3, 1));
        System.out.println(s.findCheapestPrice(3, dos, 0, 2, 1));
        System.out.println(s.findCheapestPrice(3, dos, 0, 2, 0));
    }
}
