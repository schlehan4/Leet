package leet;

import java.lang.reflect.Array;

import com.google.common.collect.Range;

/*You are given two integers n and k.

A positive integer x is called compatible if it satisfies both of the following conditions:

    abs(n - x) <= k
    (n & x) == 0

Return the sum of all compatible integers x. */

public class SumOfCompatibleNumbers {
    public int sumOfGoodIntegers(int n, int k) {
        Range range = findRange(n, k);
        int sum = 0;
        for (int i = range.getLower(); i <= range.getUpper(); i++) {
            if ((i & n) == 0) {
                sum += i;
            }
        }
        return sum;
    }

    private Range findRange(int n, int k) {
        int upper = Math.max((n - k), (n + k));
        int lower = Math.max(1, Math.min((n - k), (n + k)));
        Range range = new Range(upper, lower);
        return range;
    }

    private class Range {
        int upper;
        int lower;

        public Range(int upper, int lower) {
            this.upper = upper;
            this.lower = lower;
        }

        public int getUpper() {
            return upper;
        }

        public int getLower() {
            return lower;
        }
    }
}
