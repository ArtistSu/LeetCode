package JavaCook;

public class Java_918 {
    /**
     * n is the length of nums
     * @TimeComplexity O(n)
     * @SpaceComplexity O(1)
     */
    public int maxSubarraySumCircular_google_l4(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int currMax = 0;
        int minSum = Integer.MAX_VALUE;
        int currMin = 0;
        int totalSum = 0;

        for (int num : nums) {
            currMax = Math.max(num, num + currMax);
            maxSum = Math.max(maxSum, currMax);

            currMin = Math.min(num, num + currMin);
            minSum = Math.min(minSum, currMin);

            totalSum += num;
        }

        if (maxSum < 0) {
            return maxSum;
        }

        return Math.max(maxSum, totalSum - minSum);
    }
}
