package leet;

import java.util.Arrays;
import java.lang.Math;

public class GoodArray {
    public GoodArray() {
    }

    public int findGoodSum(int current, int[] compare) {
        int newSum = Arrays.stream(compare).sum();
        return current > newSum ? current : newSum;
    }

    public long maximumSubarraySum(int[] nums, int k) {
        int goodSum = -1_000_000_000;
        ;
        int arrayLenght = nums.length;
        for (int i = 0; i < arrayLenght - 1; i++) {
            int num = nums[i];
            for (int j = i + 1; j < arrayLenght; j++) {
                if (Math.abs(nums[j] - num) == k) {
                    int[] subArr = new int[(j - i) + 1];
                    subArr = Arrays.copyOfRange(nums, i, j + 1);
                    goodSum = findGoodSum(goodSum, subArr);
                }

            }
        }
        return goodSum;
    }
}
