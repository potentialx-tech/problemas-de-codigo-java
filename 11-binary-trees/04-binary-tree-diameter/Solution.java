import java.util.*;

public class Solution {
    static int mejor;

    public static int diameterOfBinaryTree(TreeNode root) {
        mejor = 0;
        altura(root);
        return mejor;
    }

    // postorden: cada nodo regresa su altura en aristas hacia abajo
    static int altura(TreeNode nodo) {
        if (nodo == null) {
            return 0;
        }
        int izq = altura(nodo.left);
        int der = altura(nodo.right);
        // el camino más largo que pasa por este nodo
        mejor = Math.max(mejor, izq + der);
        return 1 + Math.max(izq, der);
    }

    // Arma el árbol desde su recorrido por niveles; null es un hueco.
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
                cola.add(nodo.left);
            }
            i++;
            if (i < valores.length && valores[i] != null) {
                nodo.right = new TreeNode(valores[i]);
                cola.add(nodo.right);
            }
            i++;
        }
        return raiz;
    }

    public static void main(String[] args) {
        System.out.println(diameterOfBinaryTree(arma(1, 2, 3, 4, 5)));
        System.out.println(diameterOfBinaryTree(arma(1, 2)));
    }
}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
