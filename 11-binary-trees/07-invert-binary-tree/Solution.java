import java.util.*;

public class Solution {
    // DFS en preorden: voltea este nodo y luego a sus hijos
    public static TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
        invertTree(root.left);
        invertTree(root.right);
        return root;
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

    // Escribe el árbol por niveles, igual que en el enunciado.
    static String aTexto(TreeNode raiz) {
        List<String> partes = new ArrayList<>();
        Queue<TreeNode> cola = new LinkedList<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            TreeNode nodo = cola.poll();
            if (nodo == null) {
                partes.add("null");
                continue;
            }
            partes.add(String.valueOf(nodo.val));
            cola.add(nodo.left);
            cola.add(nodo.right);
        }
        while (!partes.isEmpty() && partes.getLast().equals("null")) {
            partes.removeLast();
        }
        return "[" + String.join(",", partes) + "]";
    }

    public static void main(String[] args) {
        System.out.println(aTexto(invertTree(arma(4, 2, 7, 1, 3, 6, 9))));
        System.out.println(aTexto(invertTree(arma(2, 1, 3))));
        System.out.println(aTexto(invertTree(arma())));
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
