package leetcode.p3732;

class Solution {
    public long maxProduct(int[] nums) {
        // the smallest abs is 0
        int maxAbs1 = 0;
        int maxAbs2 = 0;
        for (int num : nums) {
            if (Math.abs(maxAbs2) < Math.abs(num)) {
                maxAbs2 = num;
            }
            if (Math.abs(maxAbs1) < Math.abs(maxAbs2)) {
                int tmp = maxAbs1;
                maxAbs1 = maxAbs2;
                maxAbs2 = tmp;
            }
        }
        // convert maxAbs1 to long first before multiply maxAbs2
        long product = maxAbs1 * 1L * maxAbs2;
        return product < 0 ? product * -100_000L : product * 100_000L;
    }
}
