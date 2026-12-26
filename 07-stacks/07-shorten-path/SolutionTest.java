import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertEquals("/home/foo", Solution.simplifyPath("/home//foo/"));
    }

    @Test
    void ejemplo2() {
        assertEquals("/home/user/Pictures",
                Solution.simplifyPath("/home/user/Documents/../Pictures"));
    }

    @Test
    void ejemplo3() {
        assertEquals("/", Solution.simplifyPath("/../"));
    }
}
