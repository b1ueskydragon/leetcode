package leetcode.p1791;

public class SolutionV1 {
    public int findCenter(int[][] edges) {
        final int n = edges.length + 1;
        final int[] freq = new int[n + 1];
        for (int[] edge : edges) {
            freq[edge[0]]++;
            freq[edge[1]]++;
        }
        for (int node = 1; node <= n; node++) {
            if (freq[node] == n - 1) {
                return node;
            }
        }
        return -1; // unreachable due to the constraint.
    }
}
