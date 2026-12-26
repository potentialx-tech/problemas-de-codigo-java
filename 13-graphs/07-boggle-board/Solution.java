import java.util.*;

public class Solution {
    static class TrieNode {
        TrieNode[] next = new TrieNode[26];   // un hijo por letra
        String word;                          // fin de una palabra
    }

    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();
        for (String w : words) {
            TrieNode node = root;
            for (char ch : w.toCharArray()) {
                int i = ch - 'a';
                if (node.next[i] == null) node.next[i] = new TrieNode();
                node = node.next[i];
            }
            node.word = w;
        }
        List<String> found = new ArrayList<>();
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                dfs(board, r, c, root, found);
            }
        }
        return found;
    }

    void dfs(char[][] b, int r, int c, TrieNode parent, List<String> out) {
        if (r < 0 || r >= b.length || c < 0 || c >= b[0].length) return;
        char ch = b[r][c];
        if (ch == '#') return;                 // ya usada en este camino
        TrieNode node = parent.next[ch - 'a'];
        if (node == null) return;              // ningún prefijo: cortamos
        if (node.word != null) {
            out.add(node.word);
            node.word = null;                  // no reportarla dos veces
        }
        b[r][c] = '#';
        dfs(b, r + 1, c, node, out);
        dfs(b, r - 1, c, node, out);
        dfs(b, r, c + 1, node, out);
        dfs(b, r, c - 1, node, out);
        b[r][c] = ch;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        char[][] uno = {
            {'o', 'a', 'a', 'n'},
            {'e', 't', 'a', 'e'},
            {'i', 'h', 'k', 'r'},
            {'i', 'f', 'l', 'v'}
        };
        char[][] dos = {{'a', 'b'}, {'c', 'd'}};
        String[] w1 = {"oath", "pea", "eat", "rain"};
        List<String> r1 = s.findWords(uno, w1);
        List<String> r2 = s.findWords(dos, new String[]{"abcb"});
        Collections.sort(r1);
        Collections.sort(r2);
        System.out.println(r1);
        System.out.println(r2);
    }
}
