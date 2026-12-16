package leetcode.p3738;

class Solution {
    public int longestSubarray(int[] nums) {
        final int n = nums.length;
        if (n == 1) {
            return 1;
        }

        // at most one replace を試す場合, すぐの左と同じ num に replace を試した方が有利.
        // 結局は non-decreasing の列挙単位で replace の試しが区切られる.
        // We need to count contiguous non-decreasing chunks' length.

        // i 含め現在 valid non-decreasing が何連続か
        final int[] prefixNonDesc = new int[n];
        prefixNonDesc[0] = 1; // itself inclusive
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                prefixNonDesc[i] = prefixNonDesc[i - 1] + 1;
            } else {
                prefixNonDesc[i] = 1;
            }
        }
        // i 含め右に valid non-decreasing が何個続くか
        final int[] suffixNonDesc = new int[n];
        suffixNonDesc[n - 1] = 1; // itself inclusive
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i + 1] >= nums[i]) {
                suffixNonDesc[i] = suffixNonDesc[i + 1] + 1;
            } else {
                suffixNonDesc[i] = 1;
            }
        }

        // assume that nums[0] is replaced to the minimum number.
        int maxLen = 1 + suffixNonDesc[1];
        for (int i = 0; i < n; i++) {

            //     prefixNonDesc[i]
            // VS  suffixNonDesc[i]
            // VS  assume that nums[i] is replaced to nums[i - 1] when nums[i - 1] > nums[i]
            // VS  assume that nums[i] is replaced to nums[i + 1] when nums[i] > nums[i + 1]

            maxLen = Math.max(maxLen, Math.max(prefixNonDesc[i], suffixNonDesc[i]));

            int cand = 0;
            if (i > 0 && i < n - 1 && nums[i - 1] > nums[i]) {
                if (nums[i - 1] <= nums[i + 1]) {
                    cand = prefixNonDesc[i - 1] + 1 + suffixNonDesc[i + 1];
                } else {
                    cand = prefixNonDesc[i - 1] + 1;
                }
            }
            maxLen = Math.max(maxLen, cand);

            if (i > 0 && i < n - 1 && nums[i] > nums[i + 1]) {
                if (nums[i + 1] < nums[i - 1]) {
                    cand = suffixNonDesc[i + 1] + 1;
                } else {
                    cand = prefixNonDesc[i - 1] + 1 + suffixNonDesc[i + 1];
                }
            }
            maxLen = Math.max(maxLen, cand);
        }

        // assume that nums[n - 1] is replaced to the maximum number.
        maxLen = Math.max(maxLen, 1 + prefixNonDesc[n - 2]);

        return maxLen;
    }
}
