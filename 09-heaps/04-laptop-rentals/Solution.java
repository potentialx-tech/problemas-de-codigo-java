import java.util.Arrays;
import java.util.PriorityQueue;

public class Solution {
    public int minMeetingRooms(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<Integer> ends = new PriorityQueue<>();
        for (int[] meeting : intervals) {
            if (!ends.isEmpty() && ends.peek() <= meeting[0]) {
                ends.poll();
            }
            ends.offer(meeting[1]);
        }
        return ends.size();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.minMeetingRooms(new int[][]{{0, 30}, {5, 10}, {15, 20}}));
        System.out.println(s.minMeetingRooms(new int[][]{{7, 10}, {2, 4}}));
        System.out.println(s.minMeetingRooms(new int[][]{{1, 5}, {2, 6}, {3, 7}, {5, 8}}));
    }
}
