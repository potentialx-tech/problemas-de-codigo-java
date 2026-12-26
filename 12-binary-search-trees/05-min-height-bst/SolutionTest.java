import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[] nums = {-10, -3, 0, 5, 9};
        TreeNode raiz = Solution.sortedArrayToBST(nums);
        assertEquals("[0,-10,5,null,-3,null,9]", TreeNode.texto(raiz));
    }

    @Test
    void ejemplo2() {
        int[] nums = {1, 3};
        TreeNode raiz = Solution.sortedArrayToBST(nums);
        assertEquals("[1,null,3]", TreeNode.texto(raiz));
    }
}
