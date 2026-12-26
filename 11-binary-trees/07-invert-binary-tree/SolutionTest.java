import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        var res = Solution.invertTree(Solution.arma(4, 2, 7, 1, 3, 6, 9));
        assertEquals("[4,7,2,9,6,3,1]", Solution.aTexto(res));
    }

    @Test
    void ejemplo2() {
        var res = Solution.invertTree(Solution.arma(2, 1, 3));
        assertEquals("[2,3,1]", Solution.aTexto(res));
    }

    @Test
    void ejemplo3() {
        var res = Solution.invertTree(Solution.arma());
        assertEquals("[]", Solution.aTexto(res));
    }
}
