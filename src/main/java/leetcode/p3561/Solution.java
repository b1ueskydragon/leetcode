package leetcode.p3561;

import java.util.ArrayDeque;

class Solution {
    // Remove the leftmost pair of adjacent characters in the string that are consecutive
    // e.g., 'ab', 'ba', 'bc', 'za', ...
    public String resultingString(String s) {
        final var stack = new ArrayDeque<Character>();
        for (int i = 0; i < s.length(); i++) {
            final char curr = s.charAt(i);
            // stack#peek == prev
            if (!stack.isEmpty() && isConsecutive(stack.peek(), curr)) {
                stack.pop();
            } else {
                stack.push(curr);
            }
        }
        final var sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        return sb.reverse().toString();
    }

    private boolean isConsecutive(char a, char b) {
        if (a > b) {
            return isConsecutive(b, a);
        }
        if (a == 'a' && b == 'z') {
            return true;
        }
        return b - a == 1;
    }
}
