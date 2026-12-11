package JavaCook;

import java.util.*;

/**
 * @author ArtistS
 * @tag
 * @prb
 * @TimeComplexity
 * @SpaceComplexity
 */
public class Java_39 {
    /**
     * @TimeComplexity O(N log N + N^D + C)
     *
     * - O(N log N): Sorting the candidates.
     * - O(N^D): Upper bound for exploring the backtracking search tree,
     *   where D = target / minCandidate is the maximum recursion depth.
     * - O(C): Copying all valid combinations into the result,
     *   where C is the total number of elements across all combinations.
     *
     * @SpaceComplexity O(N + D + C)
     *
     * - O(N): Sorting space (depending on the sorting implementation).
     * - O(D): Recursion stack and current path, where
     *   D = target / minCandidate.
     * - O(C): Space required to store all valid combinations.
     *
     * Auxiliary Space (excluding output):
     * O(N + D)
     *
     */
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();

        // For pruning
        Arrays.sort(candidates);

        backtrack(candidates, target, res, new ArrayList<Integer>(),0);

        return res;
    }

    public void backtrack(int[] candiates, int remaining, List<List<Integer>> res, List<Integer> path, int start) {
        if (remaining == 0) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = start; i < candiates.length; i++) {
            int picked = candiates[i];
            if (picked > remaining) {
                return;
            }
            path.add(picked);
            backtrack(candiates, remaining-picked, res, path, i);
            path.remove(path.size() - 1);
        }
    }
}