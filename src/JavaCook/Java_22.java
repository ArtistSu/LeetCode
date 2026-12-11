package JavaCook;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * @author ArtistS
 * @tag
 * @prb
 * @TimeComplexity
 * @SpaceComplexity
 */
public class Java_22 {
    /**
     * @TimeComplexity O(4^n / sqrt(n))
     * "The number of valid combinations is the nth Catalan number, C_n. Since each combination has a length of 2n,
     * constructing all result strings takes O(n * C_n), which simplifies to O(4^n / sqrt(n))."
     * refer to Catalan number
     *
     * @SpaceComplexity O(n)
     * "The auxiliary space complexity is O(n), because the maximum recursion depth is 2n, and the StringBuilder also
     * requires O(n) space. Excluding the auxiliary space, the output requires O(n * C_n) space."
     */
    public List<String> generateParenthesis_google_l4(int n) {
        List<String> res = new ArrayList<>();

        backtrack(n, 0, 0, res, new StringBuilder());

        return res;
    }

    public void backtrack(int n, int open, int close, List<String> res, StringBuilder path) {
        if (path.length() == 2 * n) {
            res.add(path.toString());
            return;
        }

        if (open < n) {
            path.append('(');
            backtrack(n, open + 1, close, res, path);
            path.deleteCharAt(path.length() - 1);
        }

        if (close < open) {
            path.append(')');
            backtrack(n, open, close + 1, res, path);
            path.deleteCharAt(path.length() - 1);
        }
    }
}