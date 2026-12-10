package leetcode.p2295;

class Solution {
    // All the values of nums are distinct.
    public int[] arrayChange(int[] nums, int[][] operations) {
        final int n = nums.length;
        final int[] valToIdx = new int[1_000_001];
        for (int i = 0; i < n; i++) {
            valToIdx[nums[i]] = i;
        }
        // It's guaranteed that op[0] exists in nums, op[1] doesn't exist in nums.
        for (int[] op : operations) {
            final int i = valToIdx[op[0]];
            nums[i] = op[1];
            // Update.
            valToIdx[nums[i]] = i;
        }
        return nums;
    }
}
