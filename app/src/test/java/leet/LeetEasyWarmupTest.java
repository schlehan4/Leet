package leet;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class LeetEasyWarmupTest {
    @Test
    public void tribonnacciTest1() {
        LeetEasyWarmup tribTest = new LeetEasyWarmup();
        assertEquals(4, tribTest.tribonacci(4));
    }

    @Test
    public void tribonnacciTest2() {
        LeetEasyWarmup tribTest = new LeetEasyWarmup();
        assertEquals(1389537, tribTest.tribonacci(25));
    }

    @Test
    public void maxDifferentTest1() {
        LeetEasyWarmup diffTest = new LeetEasyWarmup();
        int[] nums = { 7, 1, 5, 4 };
        assertEquals(4, diffTest.maximumDifference(nums));
    }

    @Test
    public void maxDifferentTest2() {
        LeetEasyWarmup diffTest = new LeetEasyWarmup();
        int[] nums = { 9, 4, 3, 2, 2 };
        assertEquals(-1, diffTest.maximumDifference(nums));
    }

    @Test
    public void maxDifferentTest3() {
        LeetEasyWarmup diffTest = new LeetEasyWarmup();
        int[] nums = { 1, 5, 2, 10 };
        assertEquals(9, diffTest.maximumDifference(nums));
    }

    @Test
    public void resultArrayTest1() {
        LeetEasyWarmup arrTest = new LeetEasyWarmup();
        int[] nums = { 2, 1, 3 };
        int[] results = { 2, 3, 1 };
        assertArrayEquals(results, arrTest.resultArray(nums));
    }

    @Test
    public void resultArrayTest2() {
        LeetEasyWarmup arrTest = new LeetEasyWarmup();
        int[] nums = { 5, 4, 3, 8 };
        int[] results = { 5, 3, 4, 8 };
        assertArrayEquals(results, arrTest.resultArray(nums));
    }
}
