public class Solution {
    public static boolean isValidBST(TreeNode root) {
        // con long, Integer.MIN_VALUE también cabe en el rango
        return valida(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    // cada nodo debe quedar estrictamente entre min y max
    private static boolean valida(TreeNode nodo, long min, long max) {
        if (nodo == null) return true;
        if (nodo.val <= min || nodo.val >= max) return false;
        // izquierda: el nodo es el nuevo máximo
        if (!valida(nodo.left, min, nodo.val)) return false;
        // derecha: el nodo es el nuevo mínimo
        return valida(nodo.right, nodo.val, max);
    }

    public static void main(String[] args) {
        TreeNode raiz = new TreeNode(5);
        raiz.left = new TreeNode(3);
        raiz.right = new TreeNode(8);
        raiz.left.right = new TreeNode(4);
        System.out.println(isValidBST(raiz));
        // ahora el 6 del dibujo
        raiz.left.right = new TreeNode(6);
        System.out.println(isValidBST(raiz));
    }
}
