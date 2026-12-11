package JavaCook;

import java.util.ArrayList;
import java.util.List;

/**
 * @author ArtistS
 * @tag
 * @prb
 * @TimeComplexity
 * @SpaceComplexity
 */
public class Java_77 {
    /**
     * Totally we have C(n,k) combinations Each combination we need copy k elements
     *
     * @TimeComplexity O(k * C ( n, k))
     * @SpaceComplexity O(k * C ( n, k))
     */
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();

        combineDigits(n, k, res, new ArrayList<Integer>(), 1);
        return res;

    }

    public void combineDigits(int n, int k, List<List<Integer>> res, List<Integer> path, int index) {
        if (k == 0) {
            res.add(new ArrayList<Integer>(path));
            return;
        }

        for (int i = index; i <= n-k+1; i++) {
            path.add(i);

            combineDigits(n, k - 1, res, path, i + 1);
            path.remove(path.size() - 1);
        }
    }
}