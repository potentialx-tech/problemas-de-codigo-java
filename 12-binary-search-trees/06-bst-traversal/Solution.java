import java.util.*;

public class Solution {
    public static List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> resultado = new ArrayList<>();
        inorden(root, resultado);
        return resultado;
    }

    static void inorden(TreeNode nodo, List<Integer> resultado) {
        if (nodo == null) {
            return;
        }
        inorden(nodo.left, resultado);
        resultado.add(nodo.val);
        inorden(nodo.right, resultado);
    }

    static void preorden(TreeNode nodo, List<Integer> resultado) {
        if (nodo == null) {
            return;
        }
        resultado.add(nodo.val);
        preorden(nodo.left, resultado);
        preorden(nodo.right, resultado);
    }

    static void postorden(TreeNode nodo, List<Integer> resultado) {
        if (nodo == null) {
            return;
        }
        postorden(nodo.left, resultado);
        postorden(nodo.right, resultado);
        resultado.add(nodo.val);
    }

    public static void main(String[] args) {
        System.out.println(inorderTraversal(TreeNode.arma(1, null, 2, 3)));
        System.out.println(inorderTraversal(TreeNode.arma()));
        TreeNode bst = TreeNode.arma(4, 2, 6, 1, 3, 5, 7);
        System.out.println(inorderTraversal(bst));
        List<Integer> pre = new ArrayList<>(), post = new ArrayList<>();
        preorden(bst, pre);
        postorden(bst, post);
        System.out.println(pre + " " + post);
    }
}

class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
    }

    // Arma el árbol con su lista por niveles; null es un hueco.
    static TreeNode arma(Integer... v) {
        if (v.length == 0 || v[0] == null) return null;
        TreeNode raiz = new TreeNode(v[0]);
        Queue<TreeNode> cola = new ArrayDeque<>();
        cola.add(raiz);
        for (int i = 1; i < v.length; i += 2) {
            TreeNode n = cola.poll();
            if (v[i] != null) cola.add(n.left = new TreeNode(v[i]));
            if (i + 1 < v.length && v[i + 1] != null)
                cola.add(n.right = new TreeNode(v[i + 1]));
        }
        return raiz;
    }
}
