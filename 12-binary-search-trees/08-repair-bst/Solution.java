import java.util.*;

public class Solution {
    static TreeNode primero, segundo, anterior;

    public static void recoverTree(TreeNode root) {
        primero = segundo = anterior = null;
        inorden(root);
        int temp = primero.val;
        primero.val = segundo.val;
        segundo.val = temp;
    }

    static void inorden(TreeNode nodo) {
        if (nodo == null) {
            return;
        }
        inorden(nodo.left);
        if (anterior != null && anterior.val > nodo.val) {
            if (primero == null) {
                primero = anterior;
            }
            segundo = nodo;
        }
        anterior = nodo;
        inorden(nodo.right);
    }

    public static void main(String[] args) {
        TreeNode a = TreeNode.arma(1, 3, null, null, 2);
        recoverTree(a);
        System.out.println(TreeNode.texto(a));
        TreeNode b = TreeNode.arma(3, 1, 4, null, null, 2);
        recoverTree(b);
        System.out.println(TreeNode.texto(b));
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

    // Lo escribe por niveles, igual que en el enunciado.
    static String texto(TreeNode raiz) {
        List<String> p = new ArrayList<>();
        Queue<TreeNode> cola = new LinkedList<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            TreeNode n = cola.poll();
            p.add(n == null ? "null" : String.valueOf(n.val));
            if (n != null) { cola.add(n.left); cola.add(n.right); }
        }
        while (!p.isEmpty() && p.get(p.size() - 1).equals("null"))
            p.remove(p.size() - 1);
        return "[" + String.join(",", p) + "]";
    }
}
