package JavaCook;

import java.util.HashMap;
import java.util.Map;

/**
 * @author ArtistS
 * @tag
 * @prb
 * @TimeComplexity
 * @SpaceComplexity
 */
public class Java_149 {
    /**
     * @TimeComplexity O(n^2) n is the length of points
     * @SpaceComplexity O(n)
     */
    public int maxPoints(int[][] points) {
        int n = points.length;

        if (n <= 2) return n;

        int res = 0;

        for (int i = 0; i < n; i++) {
            Map<String, Integer> map = new HashMap<>();
            int duplicate = 0;
            int maxCount = 0;

            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];

                if (dx == 0 && dy == 0) {
                    duplicate++;
                    continue;
                }

                int gcd = gcd(Math.abs(dx), Math.abs(dy));
                dx = dx / gcd;
                dy = dy / gcd;

                if (dx < 0 || (dx == 0 && dy < 0)) {
                    dx = -dx;
                    dy = -dy;
                }

                String key = dx + "," + dy;
                int count = map.getOrDefault(key, 0) + 1;
                map.put(key, count);

                maxCount = Math.max(maxCount, count);
            }

            res = Math.max(res, maxCount + duplicate + 1);
        }
        return res;
    }

    public int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}