package leetcode.p0278;

/**
 * The isBadVersion API is defined in the parent class VersionControl.
 * boolean isBadVersion(int version);
 * <p>
 * All the versions after a bad version are also bad.
 */
class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l = 1;
        int r = n;
        while (l < r) {
            // left-aligned center
            // do not fix l in the center
            int m = l + (r - l) / 2;
            if (!isBadVersion(m)) {
                // try the right half
                l = m + 1;
            } else {
                // still m can be the answer yet attemptable
                r = m;
            }
        }
        return r;
    }
}

/**
 * A mocked return value.
 */
class VersionControl {
    boolean isBadVersion(int version) {
        return false;
    }
}
