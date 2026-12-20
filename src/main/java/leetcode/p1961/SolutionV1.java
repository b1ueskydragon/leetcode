package leetcode.p1961;

class SolutionV1 {
    public boolean isPrefixString(String s, String[] words) {
        final var sb = new StringBuilder();
        for (String word : words) {
            sb.append(word);
            if (sb.toString().equals(s)) {
                return true;
            }
        }
        return false;
    }
}
