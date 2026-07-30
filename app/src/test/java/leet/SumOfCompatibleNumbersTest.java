package leet;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class SumOfCompatibleNumbersTest {
    @Test
    public void maximumSubarraySumtest1() {
        SumOfCompatibleNumbers testSum = new SumOfCompatibleNumbers();
        int n = 2;
        int k= 3;
        assertEquals(10,testSum.sumOfGoodIntegers(n, k));
    }

}
