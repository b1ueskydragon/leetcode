package leetcode.p2256;

class Solution {
    public int minimumAverageDifference(int[] nums) {
        final int n = nums.length;
        // 10^5 * 10^5 < Long
        final long[] prefixSum = new long[n];
        prefixSum[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + 1L * nums[i];
        }
        int minDiff = Integer.MAX_VALUE;
        int minDiffIndex = 0;
        for (int i = 0; i < n; i++) {
            final long left = prefixSum[i] / (i + 1);
            final long right = i == n - 1 ? 0 : (prefixSum[n - 1] - prefixSum[i]) / (n - 1 - i);
            int diff = (int) Math.abs(left - right);
            // If there are multiple such indices, return the smallest one.
            if (minDiff > diff) {
                minDiff = diff;
                minDiffIndex = i;
            }
        }
        return minDiffIndex;
    }
}
