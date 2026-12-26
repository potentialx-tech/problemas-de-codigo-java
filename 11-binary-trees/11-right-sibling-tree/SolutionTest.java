import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        var res = Solution.connect(Solution.arma(1, 2, 3, 4, 5, 6, 7));
        assertEquals("[1,#,2,3,#,4,5,6,7,#]", Solution.porNext(res));
    }

    @Test
    void ejemplo2() {
        var res = Solution.connect(Solution.arma());
        assertEquals("[]", Solution.porNext(res));
    }
}
