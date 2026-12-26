import java.util.ArrayList;
import java.util.List;

class MinHeap {
    private final int[] heap;
    private int size;

    MinHeap(int capacity) {
        heap = new int[capacity];
    }

    int size() { return size; }

    int peek() { return heap[0]; }

    void insert(int value) {
        heap[size] = value;
        siftUp(size);
        size++;
    }

    private void siftUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap[parent] <= heap[i]) return;
            swap(i, parent);
            i = parent;
        }
    }

    int remove() {
        int top = heap[0];
        size--;
        heap[0] = heap[size];
        siftDown(0);
        return top;
    }

    private void siftDown(int i) {
        while (true) {
            int left = 2 * i + 1, right = 2 * i + 2, smallest = i;
            if (left < size && heap[left] < heap[smallest]) smallest = left;
            if (right < size && heap[right] < heap[smallest]) smallest = right;
            if (smallest == i) return;
            swap(i, smallest);
            i = smallest;
        }
    }

    private void swap(int a, int b) {
        int t = heap[a];
        heap[a] = heap[b];
        heap[b] = t;
    }
}

class KthLargest {
    private final int k;
    private final MinHeap heap;

    KthLargest(int k, int[] nums) {
        this.k = k;
        this.heap = new MinHeap(k + 1);
        for (int num : nums) add(num);
    }

    int add(int val) {
        heap.insert(val);
        if (heap.size() > k) heap.remove();
        return heap.peek();
    }
}

public class Solution {
    static List<Integer> run(int k, int[] nums, int... adds) {
        KthLargest kth = new KthLargest(k, nums);
        List<Integer> out = new ArrayList<>();
        for (int val : adds) out.add(kth.add(val));
        return out;
    }

    public static void main(String[] args) {
        System.out.println(run(3, new int[]{4, 5, 8, 2}, 3, 5, 10, 9, 4));
        System.out.println(run(4, new int[]{7, 7, 7, 7, 8, 3}, 2, 10, 9, 9));
    }
}
