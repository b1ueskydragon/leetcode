package leetcode.p1796;

class Solution {
    // s consists of only lowercase English letters and digits.
    public int secondHighest(String s) {
        // 0-9
        final boolean[] exists = new boolean[10];
        for (int i = 0; i < s.length(); i++) {
            final char c = s.charAt(i);
            if (c - '0' >= 0 && c - '0' <= 9) {
                exists[c - '0'] = true;
            }
        }
        int largest = -1;
        int secondLargest = -1;
        for (int d = 9; d >= 0; d--) {
            if (!exists[d]) {
                continue;
            }
            secondLargest = Math.max(secondLargest, d);
            // keep the order
            if (secondLargest > largest) {
                int tmp = secondLargest;
                secondLargest = largest;
                largest = tmp;
            }
        }
        return secondLargest;
    }
}
