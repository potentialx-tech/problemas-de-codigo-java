import java.util.*;

public class Solution {
    // 0 = falso, 1 = verdadero, 2 = OR, 3 = AND
    public static boolean evaluateTree(TreeNode root) {
        // una hoja ya es su propio valor
        if (root.left == null) {
            return root.val == 1;
        }
        // postorden: primero los dos hijos, luego el operador
        boolean izq = evaluateTree(root.left);
        boolean der = evaluateTree(root.right);
        return root.val == 2 ? izq || der : izq && der;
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
        System.out.println(evaluateTree(arma(2, 1, 3, null, null, 0, 1)));
        System.out.println(evaluateTree(arma(0)));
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
