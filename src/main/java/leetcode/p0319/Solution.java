package leetcode.p0319;

class Solution {
    public int bulbSwitch(int n) {

        // the number of divisors
        // odd: on (square numbers only)
        // even: off
        // e.g., n=10,
        // bulb 1 = round 1 <--- on
        // bulb 2 = round 1,2
        // bulb 3 = round 1,3
        // bulb 4 = round 1,2,4 <--- on
        // bulb 5 = round 1,5
        // bulb 6  = round 1,2,3,6
        // bulb 7 = round 1,7
        // bulb 8  = round 1,2,4,8
        // bulb 9  = round 1,3,9 <--- on
        // bulb 10 = round 1,2,5,10

        // count square numbers
        int count = 0;
        for (int i = 1; i <= n && i * i <= n; i++) {
            count++;
        }
        return count;
    }

}
