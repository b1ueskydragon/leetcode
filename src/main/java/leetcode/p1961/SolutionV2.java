package leetcode.p1961;

class SolutionV2 {
    public boolean isPrefixString(String s, String[] words) {
        int pos = 0;
        for (String word : words) {
            if (!s.startsWith(word, pos)) {
                return false;
            }
            pos += word.length();
            if (pos == s.length()) {
                return true;
            }
        }
        return false; // has not reached to the s.length
    }
}
