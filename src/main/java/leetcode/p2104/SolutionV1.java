package leetcode.p2104;

class SolutionV1 {
    public long subArrayRanges(int[] nums) {
        final int n = nums.length;
        long acc = 0;
        // fit the left position first and move the right point.
        for (int i = 0; i < n; i++) {
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;
            for (int j = i; j < n; j++) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                acc += (1L * max - min);
            }
        }
        return acc;
    }
}
