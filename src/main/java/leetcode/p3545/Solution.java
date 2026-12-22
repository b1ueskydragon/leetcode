package leetcode.p3545;

import java.util.Arrays;

class Solution {
    // At most k types.
    public int minDeletion(String s, int k) {
        final int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        // Remove the character which has lesser count (whatever works).
        Arrays.sort(freq);
        int acc = 0;
        for (int i = 0; i < 26 - k; i++) {
            acc += freq[i];
        }
        return acc;
    }
}
