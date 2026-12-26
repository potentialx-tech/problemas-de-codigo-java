import java.util.ArrayList;
import java.util.List;

public class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backtrack(nums, current, used, result);
        return result;
    }

    private void backtrack(int[] nums, List<Integer> current,
                           boolean[] used, List<List<Integer>> result) {
        if (current.size() == nums.length) {   // caso base
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            used[i] = true;                     // elegir
            current.add(nums[i]);
            backtrack(nums, current, used, result);   // explorar
            current.remove(current.size() - 1);   // deshacer
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.permute(new int[]{1, 2, 3}));
        System.out.println(s.permute(new int[]{0, 1}));
        System.out.println(s.permute(new int[]{1}));
    }
}
