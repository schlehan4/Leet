package leet;

import static org.junit.Assert.assertArrayEquals;

import org.junit.Test;

public class ArrayByElementSignTest {
    @Test
    public void sortTest1() {
        ArrayByElementSign sortTest = new ArrayByElementSign();
        int[] arr = { 3, 1, -2, -5, 2, -4 };
        int[] expected = { 3, -2, 1, -5, 2, -4 };
        assertArrayEquals(expected, sortTest.rearrangeArray(arr));
    }

    @Test
    public void sortTest2() {
        ArrayByElementSign sortTest = new ArrayByElementSign();
        int[] arr = { -1, 1 };
        int[] expected = { 1, -1 };
        assertArrayEquals(expected, sortTest.rearrangeArray(arr));
    }

    @Test
    public void sortTest3() {
        ArrayByElementSign sortTest = new ArrayByElementSign();
        int[] arr = { 28, -41, 22, -8, -37, 46, 35, -9, 18, -6, 19, -26, -37, -10, -9, 15, 14, 31 };
        int[] expected = { 28, -41, 22, -8, 46, -37, 35, -9, 18, -6, 19, -26, 15, -37, 14, -10, 31, -9 };
        assertArrayEquals(expected, sortTest.rearrangeArray(arr));
    }
}
