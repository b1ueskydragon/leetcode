package leetcode.p3946;

import java.util.Arrays;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        final int[] factorFreq = new int[1501];
        int minPrice = 1501;
        for (int[] item : items) {
            factorFreq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }
        final int[] freeGet = new int[items.length];
        for (int i = 0; i < items.length; i++) {
            final int factor = items[i][0];
            for (int j = factor; j <= 1500; j = j + factor) {
                freeGet[i] += factorFreq[j];
            }
            freeGet[i]--; // remove i-th item itself.
        }
        // budgetDp[i] := ちょうどの i budget での初期選択時にもらえる item 数
        final int[] budgetDp = new int[budget + 1];
        Arrays.fill(budgetDp, -1); // -1 は「ちょうど」にはならない状態
        budgetDp[0] = 0;
        for (int i = 0; i < items.length; i++) {
            final int price = items[i][1];
            final int freeGetCount = freeGet[i];
            // 初期購入する
            // 降順に走査し, 今の item で更新した値を同じ loop 内で再利用しない
            // e.g., A と B はどちらも price=3, 特典込みで A は2個、B は4個
            // A を処理済みで dp[3] = 2 の状態から, B を処理する
            // 昇順: dp[3] = 4 (B) に更新してから読む -> dp[6] = 8 (B + B)
            // 降順: dp[3] = 2 (A) を更新前に読む -> dp[6] = 6 (A + B)
            for (int j = budget - price; j >= 0; j--) {
                if (budgetDp[j] == -1) {
                    continue;
                }
                // i-th item の単独購入は j=0 case.
                budgetDp[j + price] = Math.max(budgetDp[j + price], budgetDp[j] + 1 + freeGetCount);
            }
        }
        int maxCount = 0;
        // 残 budget で最安の商品をできるだけ買う, 追加分の初回特典は数えない
        // 「最安商品の初回購入 + freeGift」はすでに上記 DP で吸収済み
        for (int i = 0; i <= budget; i++) {
            if (budgetDp[i] == -1) {
                continue;
            }
            maxCount = Math.max(maxCount, budgetDp[i] + (budget - i) / minPrice);
        }
        return maxCount;
    }
}
