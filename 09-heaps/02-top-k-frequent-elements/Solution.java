import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Solution {
    public static int[] topKFrequent(int[] nums, int k) {
        // número -> cuántas veces aparece
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) {
            freq.put(n, freq.getOrDefault(n, 0) + 1);
        }
        // min-heap: arriba queda el menos frecuente
        Comparator<Integer> cmp = (a, b) -> freq.get(a) - freq.get(b);
        PriorityQueue<Integer> heap = new PriorityQueue<>(cmp);
        for (int n : freq.keySet()) {
            heap.offer(n);
            if (heap.size() > k) {
                heap.poll(); // sale el menos frecuente
            }
        }
        // el heap suelta del menos al más frecuente
        int[] res = new int[k];
        for (int i = k - 1; i >= 0; i--) {
            res[i] = heap.poll();
        }
        return res;
    }

    public static void main(String[] args) {
        int[] nums = {4, 1, 4, 2, 4, 1, 3, 1, 4};
        int[] res = topKFrequent(nums, 2);
        System.out.println(Arrays.toString(res));
    }
}
