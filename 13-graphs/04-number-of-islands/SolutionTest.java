import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    private static char[][] mapa(String... filas) {
        char[][] g = new char[filas.length][];
        for (int i = 0; i < filas.length; i++) g[i] = filas[i].toCharArray();
        return g;
    }

    @Test
    void ejemplo1() {
        char[][] grid = mapa("11110", "11010", "11000", "00000");
        assertEquals(1, Solution.numIslands(grid));
    }

    @Test
    void ejemplo2() {
        char[][] grid = mapa("11000", "11000", "00100", "00011");
        assertEquals(3, Solution.numIslands(grid));
    }
}
