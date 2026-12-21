package leetcode.p2104;

import java.util.ArrayDeque;

class SolutionV2 {
    public long subArrayRanges(int[] nums) {
        if (nums.length < 2) {
            return 0;
        }

        // [3,5,1,4,2,3]
        //    1   3   5  (descStack; index)
        // 4 (i=3) を max と持つ区間
        // [2,3], [2,4], [2,5], [3,3], [3,4], [3,5]
        // = 6つ. self is inclusive, head 2 types (i=2,3) * end 3 types (i=3,4,5) = + 6*4
        // 5 (i=1) を max と持つ区間
        // [0,1]~[0,5], [1,1]~[1,5] = 10つ (2*5) = + 10*5
        // 3 (i=5) を max と持つ区間
        // [4,5], [5,5] = 2つ (2*1) = + 2*3
        // +
        // i=0,2,4 区間も別途 (pop 途中足す)

        // [3,5,1,4,2,3]
        //      2   4 5 (ascStack; index)
        // 3 (i=0) を min と持つ区間
        // [0,0] [0,1] = 2つ = - 2*3
        // 1 (i=2) を min と持つ区間
        // [0,2]~[0,5], [1,1]~[1,5], [2,3]~[2,5] = 12つ = - 12*1
        // 2 (i=4) ... = - 4*2
        // 3 (i=5) ... = - 1*3
        // +
        // i=1,3 区間も別途 (pop 途中足す)

        final int n = nums.length;
        // 直前に push したものが大きい必要がある.
        final var descStack = new ArrayDeque<Integer>();
        // 直前に push したものが小さい必要がある.
        final var ascStack = new ArrayDeque<Integer>();

        long maxAcc = 0;
        long minAcc = 0;

        for (int i = 0; i < n; i++) {
            while (!descStack.isEmpty() && nums[descStack.peek()] <= nums[i]) {
                // won't be stacked but need to be accumulated.
                final int r = descStack.pop();
                final int l = descStack.isEmpty() ? -1 : descStack.peek();
                final int weight = nums[r];
                final int head = r - l;
                // i で pop された r が max/min になれる区間は, 右端が i - 1 までに限られる.
                // その上限が確定した時点で, r が担当する全区間の寄与をここで足す.
                final int end = i - r;
                maxAcc += 1L * weight * head * end;
            }
            descStack.push(i);

            while (!ascStack.isEmpty() && nums[ascStack.peek()] >= nums[i]) {
                // won't be stacked but need to be accumulated.
                final int r = ascStack.pop();
                final int l = ascStack.isEmpty() ? -1 : ascStack.peek();
                final int weight = nums[r];
                final int head = r - l;
                final int end = i - r;
                minAcc += 1L * weight * head * end;
            }
            ascStack.push(i);
        }

        while (!descStack.isEmpty()) {
            final int r = descStack.pop();
            final int l = descStack.isEmpty() ? -1 : descStack.peek();
            final int weight = nums[r];
            final int head = r - l;
            // 最終的に stack に残っている時点で nums[r] が右側でずっと max/min.
            final int end = n - r;
            maxAcc += 1L * weight * head * end;
        }

        while (!ascStack.isEmpty()) {
            final int r = ascStack.pop();
            final int l = ascStack.isEmpty() ? -1 : ascStack.peek();
            final int weight = nums[r];
            final int head = r - l;
            final int end = n - r;
            minAcc += 1L * weight * head * end;
        }

        return maxAcc - minAcc;
    }
}
