package leet;

import static org.junit.Assert.assertArrayEquals;

import org.junit.Test;

public class SortArrayByParityTest {
    @Test
    public void sortTest1() {
        SortArrayByParity sortTest = new SortArrayByParity();
        int[] nums = { 4, 2, 5, 7 };
        int[] expected = { 4, 5, 2, 7 };
        assertArrayEquals(expected, sortTest.sortArrayByParityII(nums));
    }

}
