import java.util.ArrayDeque;
import java.util.Deque;

public class Solution {
    public static boolean isValid(String s) {
        // pila con los cierres que esperamos
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            // apertura: apilamos el cierre que esperamos
            if (c == '(') stack.push(')');
            else if (c == '[') stack.push(']');
            else if (c == '{') stack.push('}');
            // cierre: tiene que ser el del tope
            else if (stack.isEmpty() || stack.pop() != c) return false;
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("{[()]}"));
        System.out.println(isValid("([)]"));
    }
}
