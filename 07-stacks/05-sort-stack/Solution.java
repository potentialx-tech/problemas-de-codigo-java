import java.util.Stack;

public class Solution {
    public static Stack<Integer> sortStack(Stack<Integer> pila) {
        if (pila.isEmpty()) return pila;
        int tope = pila.pop();
        sortStack(pila);         // ordena lo que queda
        insertar(pila, tope);    // y mete el tope en su lugar
        return pila;
    }

    private static void insertar(Stack<Integer> pila, int valor) {
        if (pila.isEmpty() || pila.peek() <= valor) {
            pila.push(valor);
            return;
        }
        int mayor = pila.pop();
        insertar(pila, valor);
        pila.push(mayor);
    }

    public static void main(String[] args) {
        Stack<Integer> a = new Stack<>();
        for (int x : new int[]{3, 1, 4, 2}) a.push(x);
        System.out.println(sortStack(a));  // del fondo al tope
        Stack<Integer> b = new Stack<>();
        for (int x : new int[]{41, 3, 32, 2, 11}) b.push(x);
        System.out.println(sortStack(b));
    }
}
