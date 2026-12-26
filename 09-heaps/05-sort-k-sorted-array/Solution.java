import java.util.Arrays;
import java.util.PriorityQueue;

public class Solution {
    public void nearlySorted(int[] arr, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        int write = 0;
        for (int num : arr) {
            heap.offer(num);
            if (heap.size() > k) {
                arr[write++] = heap.poll();
            }
        }
        while (!heap.isEmpty()) {
            arr[write++] = heap.poll();
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] first = {6, 5, 3, 2, 8, 10, 9};
        s.nearlySorted(first, 3);
        System.out.println(Arrays.toString(first));

        int[] second = {1, 4, 5, 2, 3, 6, 7, 8, 9, 10};
        s.nearlySorted(second, 2);
        System.out.println(Arrays.toString(second));
    }
}
