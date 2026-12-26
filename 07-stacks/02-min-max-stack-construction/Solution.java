import java.util.ArrayDeque;
import java.util.Deque;

public class Solution {
    static class MinStack {
        // cada entrada guarda {valor, mínimo hasta ese momento}
        private final Deque<int[]> pila = new ArrayDeque<>();

        public void push(int val) {
            int minimo = pila.isEmpty() ? val
                    : Math.min(val, pila.peek()[1]);
            pila.push(new int[]{val, minimo});
        }

        public void pop() {
            pila.pop();
        }

        public int top() {
            return pila.peek()[0];
        }

        public int getMin() {
            return pila.peek()[1];
        }
    }

    public static void main(String[] args) {
        MinStack s = new MinStack();
        s.push(-2);
        s.push(0);
        s.push(-3);
        System.out.println(s.getMin());
        s.pop();
        System.out.println(s.top());
        System.out.println(s.getMin());
    }
}
