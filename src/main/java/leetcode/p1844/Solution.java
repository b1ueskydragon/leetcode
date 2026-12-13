package leetcode.p1844;

class Solution {
    public String replaceDigits(String s) {
        final var sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            sb.append((char) (s.charAt(i) + ((i & 1) == 1 ? s.charAt(i - 1) - '0' : 0)));
        }
        return sb.toString();
    }
}
