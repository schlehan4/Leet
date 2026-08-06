package leet;

public class DecentPeriod {
    /*
     * You are given an integer array prices representing the daily price history of
     * a stock, where prices[i] is the stock price on the ith day.
     * 
     * A smooth descent period of a stock consists of one or more contiguous days
     * such that the price on each day is lower than the price on the preceding day
     * by exactly 1. The first day of the period is exempted from this rule.
     * 
     * Return the number of smooth descent periods.
     */
    public long getDescentPeriods(int[] prices) {
        long smoothCounter = 0;
        int currentCounter = 0;
        for (int i = 0; i < prices.length; i++) {
            if (i == 0) {
                currentCounter++;
            } else if (prices[i - 1] - prices[i] == 1) {
                currentCounter++;
            } else if (prices[i - 1] - prices[i] != 1 && currentCounter != 0) {
                smoothCounter += currentCounter * (currentCounter + 1) / 2;
                currentCounter = 1;
            }
        }
        smoothCounter += currentCounter * (currentCounter + 1) / 2;
        return smoothCounter;
    }
}
