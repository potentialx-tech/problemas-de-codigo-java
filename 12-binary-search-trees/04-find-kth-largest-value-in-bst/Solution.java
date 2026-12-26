import java.util.*;

public class Solution {
    public static int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> pila = new ArrayDeque<>();
        TreeNode nodo = root;
        while (true) {
            while (nodo != null) {
                pila.push(nodo);
                nodo = nodo.left;
            }
            nodo = pila.pop();
            k--;
            if (k == 0) {
                return nodo.val;
            }
            nodo = nodo.right;
        }
    }

    public static void main(String[] args) {
        TreeNode a = TreeNode.arma(3, 1, 4, null, 2);
        System.out.println(kthSmallest(a, 1));
        TreeNode b = TreeNode.arma(5, 3, 6, 2, 4, null, null, 1);
        System.out.println(kthSmallest(b, 3));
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
