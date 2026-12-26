package leetcode.p3842;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        final int limit = 101;
        // A Java long has only 64 bits so 1L << 100 cannot set bit 100.
        // Use an array instead.
        final boolean[] isOn = new boolean[limit];
        for (int b : bulbs) {
            isOn[b] = !isOn[b];
        }
        final List<Integer> ons = new ArrayList<>();
        for (int b = 1; b < limit; b++) {
            if (isOn[b]) {
                ons.add(b);
            }
        }
        return ons;
    }
}
