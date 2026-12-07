package leetcode.p2086;

import java.util.HashSet;
import java.util.Set;

class Solution {
    public int minimumBuckets(String hamsters) {
        // Choose the right side, basically, if the right side is not available,
        // then choose the left side.
        // If the left side already has been chosen, skip adding the right side.
        final Set<Integer> chosen = new HashSet<>();
        final int n = hamsters.length();
        // "H" ("." should be 0)
        if (n == 1 && hamsters.charAt(0) == 'H') {
            return -1;
        }
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // "HH..."
                if (i == 0 && hamsters.charAt(i + 1) == 'H') {
                    return -1;
                }
                // "...HH"
                if (i == n - 1 && hamsters.charAt(i - 1) == 'H') {
                    return -1;
                }
                // ".HHH."
                if (i > 0 && i < n - 1 && hamsters.charAt(i - 1) == 'H' && hamsters.charAt(i + 1) == 'H') {
                    return -1;
                }
                if (i < n - 1 && hamsters.charAt(i + 1) == '.' && !chosen.contains(i - 1)) {
                    chosen.add(i + 1);
                } else if (i > 0) {
                    chosen.add(i - 1);
                }
            }
        }
        return chosen.size();
    }
}
