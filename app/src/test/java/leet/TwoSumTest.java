package leet;

import static org.junit.Assert.assertArrayEquals;

import org.junit.Test;

public class TwoSumTest {

    @Test
    public void twoSumTest1() {
        TwoSum sum = new TwoSum();
        int[] nums = { 2, 7, 11, 15 };
        int target = 9;
        int[] exp = { 0, 1 };
        assertArrayEquals(exp, sum.twoSum(nums, target));
    }

}
