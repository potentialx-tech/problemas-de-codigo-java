import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.*;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        char[][] board = {
            {'o', 'a', 'a', 'n'},
            {'e', 't', 'a', 'e'},
            {'i', 'h', 'k', 'r'},
            {'i', 'f', 'l', 'v'}
        };
        String[] words = {"oath", "pea", "eat", "rain"};
        List<String> r = new Solution().findWords(board, words);
        assertEquals(Set.of("eat", "oath"), new HashSet<>(r));
    }

    @Test
    void ejemplo2() {
        char[][] board = {{'a', 'b'}, {'c', 'd'}};
        String[] words = {"abcb"};
        List<String> r = new Solution().findWords(board, words);
        assertEquals(List.of(), r);
    }
}
