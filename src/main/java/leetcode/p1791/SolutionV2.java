package leetcode.p1791;

public class SolutionV2 {
    public int findCenter(int[][] edges) {
        final int u1 = edges[0][0];
        final int v1 = edges[0][1];
        final int u2 = edges[1][0];
        final int v2 = edges[1][1];
        if (u1 == u2 || u1 == v2) {
            return u1;
        } else {
            return v1;
        }
    }
}
