import java.util.*;

public class Solution {
    // el siguiente nodo en inorden, usando el puntero al padre
    public static TreeNode inorderSuccessor(TreeNode node) {
        // caso 1: hay hijo derecho; el sucesor es el más a la izquierda
        if (node.right != null) {
            TreeNode actual = node.right;
            while (actual.left != null) {
                actual = actual.left;
            }
            return actual;
        }
        // caso 2: subimos mientras vengamos desde la derecha
        TreeNode actual = node;
        while (actual.parent != null && actual.parent.right == actual) {
            actual = actual.parent;
        }
        return actual.parent;
    }

    static String valor(TreeNode nodo) {
        return nodo == null ? "null" : String.valueOf(nodo.val);
    }

    // Arma el árbol por niveles y le pone a cada nodo su padre.
    static TreeNode arma(Integer... valores) {
        if (valores.length == 0 || valores[0] == null) {
            return null;
        }
        TreeNode raiz = new TreeNode(valores[0]);
        Queue<TreeNode> cola = new ArrayDeque<>();
        cola.add(raiz);
        int i = 1;
        while (i < valores.length) {
            TreeNode nodo = cola.poll();
            if (valores[i] != null) {
                nodo.left = new TreeNode(valores[i]);
                nodo.left.parent = nodo;
                cola.add(nodo.left);
            }
            i++;
            if (i < valores.length && valores[i] != null) {
                nodo.right = new TreeNode(valores[i]);
                nodo.right.parent = nodo;
                cola.add(nodo.right);
            }
            i++;
        }
        return raiz;
    }

    // Busca el nodo con ese valor (en los ejemplos no se repiten).
    static TreeNode busca(TreeNode nodo, int valor) {
        if (nodo == null || nodo.val == valor) {
            return nodo;
        }
        TreeNode izq = busca(nodo.left, valor);
        return izq != null ? izq : busca(nodo.right, valor);
    }

    public static void main(String[] args) {
        TreeNode a = arma(2, 1, 3);
        System.out.println(valor(inorderSuccessor(busca(a, 1))));
        TreeNode b = arma(5, 3, 6, 2, 4, null, null, 1);
        System.out.println(valor(inorderSuccessor(busca(b, 6))));
        System.out.println(valor(inorderSuccessor(busca(b, 4))));
    }
}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode parent;

    TreeNode(int val) {
        this.val = val;
    }
}
