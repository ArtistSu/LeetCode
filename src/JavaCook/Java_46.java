package JavaCook;

import java.util.*;

/**
 * @author ArtistS
 * @tag Array Backtracking
 * @prb https://leetcode.com/problems/permutations/description/ Time complexity: O(n!) Space complexity: O(n)
 */
public class Java_46 {
    /**
     * Time complexity: O(n * n!)
     * Space complexity: O(n * n!)
     */
    public List<List<Integer>> permute_google_l4(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        boolean[] used = new boolean[nums.length];

        backtrack(nums, res, new ArrayList<Integer>(), used);

        return res;
    }

    public void backtrack(int[] nums, List<List<Integer>> res, List<Integer> path, boolean[] used) {
        if (path.size() == nums.length) {
            res.add(new ArrayList<Integer>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (!used[i]) {
                path.add(nums[i]);
                used[i] = true;
                backtrack(nums, res, path, used);
                path.remove(path.size() - 1);
                used[i] = false;
            }
        }
    }
}