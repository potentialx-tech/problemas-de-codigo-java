import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

class MedianFinder {
    private final PriorityQueue<Integer> low =
            new PriorityQueue<>(Collections.reverseOrder());
    private final PriorityQueue<Integer> high = new PriorityQueue<>();

    void addNum(int num) {
        low.offer(num);
        high.offer(low.poll());
        if (high.size() > low.size()) {
            low.offer(high.poll());
        }
    }

    double findMedian() {
        if (low.size() > high.size()) return low.peek();
        return (low.peek() + high.peek()) / 2.0;
    }
}

public class Solution {
    public static void main(String[] args) {
        MedianFinder first = new MedianFinder();
        first.addNum(1);
        first.addNum(2);
        double a = first.findMedian();
        first.addNum(3);
        double b = first.findMedian();
        System.out.println(a + ", " + b);

        MedianFinder second = new MedianFinder();
        List<Double> medians = new ArrayList<>();
        for (int num : new int[]{5, 15, 1, 3}) {
            second.addNum(num);
            medians.add(second.findMedian());
        }
        System.out.println(medians);
    }
}
