import java.util.List;
import java.util.Stack;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        Stack<Integer> pila = new Stack<>();
        for (int x : new int[]{3, 1, 4, 2}) pila.push(x);
        assertEquals(List.of(1, 2, 3, 4), Solution.sortStack(pila));
    }

    @Test
    void ejemplo2() {
        Stack<Integer> pila = new Stack<>();
        for (int x : new int[]{41, 3, 32, 2, 11}) pila.push(x);
        assertEquals(List.of(2, 3, 11, 32, 41), Solution.sortStack(pila));
    }
}
