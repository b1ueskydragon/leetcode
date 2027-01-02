package leetcode.p1796;

class Solution {
    // s consists of only lowercase English letters and digits.
    public int secondHighest(String s) {
        // the possible max bit is (1 << 10) - 1
        // MSB represents 9 and LSB represents 0
        int bit = 0;
        for (int i = 0; i < s.length(); i++) {
            final int d = s.charAt(i) - '0'; // assume as a digit
            if (d >= 0 && d <= 9) {
                bit |= (1 << d); // an existence check (0->1) is enough
            }
        }
        int digit = 0, first = -1, second = -1;
        while (bit > 0) {
            if ((bit & 1) == 1) {
                second = Math.max(second, digit);
                final int a = Math.max(first, second);
                final int b = Math.min(first, second);
                first = a;
                second = b;
            }
            bit >>>= 1;
            digit++;
        }
        return second;
    }
}
