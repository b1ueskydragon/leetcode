package leetcode.p2053;

import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        final Map<String, Integer> freq = new HashMap<>();
        for (String s : arr) {
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }
        int i = 1;
        for (String s : arr) {
            if (freq.get(s) == 1 && i++ == k) {
                return s;
            }
        }
        return "";
    }
}
