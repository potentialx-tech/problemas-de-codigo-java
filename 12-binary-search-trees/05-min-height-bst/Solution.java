import java.util.*;

public class Solution {
    public static TreeNode sortedArrayToBST(int[] nums) {
        return construye(nums, 0, nums.length - 1);
    }

    static TreeNode construye(int[] nums, int ini, int fin) {
        if (ini > fin) {
            return null;
        }
        int medio = (ini + fin) / 2;
        TreeNode nodo = new TreeNode(nums[medio]);
        nodo.left = construye(nums, ini, medio - 1);
        nodo.right = construye(nums, medio + 1, fin);
        return nodo;
    }

    public static void main(String[] args) {
        int[] a = {-10, -3, 0, 5, 9};
        System.out.println(TreeNode.texto(sortedArrayToBST(a)));
        int[] b = {1, 3};
        System.out.println(TreeNode.texto(sortedArrayToBST(b)));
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
