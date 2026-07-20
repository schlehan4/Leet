package leet;

import org.junit.Test;
import static org.junit.Assert.*;

public class GoodArrayTest {
    @Test
    public void maximumSubarraySumtest1() {
        GoodArray classUnderTest = new GoodArray();
        int[] num1 = { 1, 2, 3, 4, 5, 6 };
        int k = 1;
        assertEquals(11, classUnderTest.maximumSubarraySum(num1, k));
    }

    @Test
    public void maximumSubarraySumtest2() {
        GoodArray classUnderTest = new GoodArray();
        int[] num2 = { -1, 3, 2, 4, 5 };
        int l = 3;
        assertEquals(11, classUnderTest.maximumSubarraySum(num2, l));
    }

    @Test
    public void maximumSubarraySumtest3() {
        GoodArray classUnderTest = new GoodArray();
        int[] num3 = { -1, -2, -3, -4 };
        int m = 2;
        assertEquals(-6, classUnderTest.maximumSubarraySum(num3, m));
    }

}
