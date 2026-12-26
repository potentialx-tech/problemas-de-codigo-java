import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    static char[][] tablero(String... filas) {
        char[][] b = new char[filas.length][];
        for (int i = 0; i < filas.length; i++) b[i] = filas[i].toCharArray();
        return b;
    }

    @Test
    void ejemplo1() {
        char[][] board = tablero("XXXX", "XOOX", "XXOX", "XOXX");
        new Solution().solve(board);
        assertArrayEquals(tablero("XXXX", "XXXX", "XXXX", "XOXX"), board);
    }

    @Test
    void ejemplo2() {
        char[][] board = tablero("X");
        new Solution().solve(board);
        assertArrayEquals(tablero("X"), board);
    }
}
