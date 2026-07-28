package leet;

import java.util.Arrays;

public class StockGame {
    public int maxProfit(int k, int[] prices) {
        int[] buy = new int[k];
        Arrays.fill(buy, Integer.MIN_VALUE);
        int[] sell = new int[k];
        for (int price : prices) {
            buy[0] = Math.max(buy[0], -price);
            for (int j = 0; j < k; j++) {
                sell[j] = Math.max(sell[j], buy[j] + price);
                if (j == 0) {
                    buy[j] = Math.max(buy[j], -price);
                } else {
                    buy[j] = Math.max(buy[j], sell[j - 1] - price);
                }

            }
        }
        return Arrays.stream(sell).max().getAsInt();
    }
}
