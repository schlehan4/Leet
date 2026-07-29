package leet;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class JumpGameTest {
    @Test
    public void maxValueTest1() {
        JumpGame jumpGame = new JumpGame();
        int[] nums = { 2, 1, 3 };
        int[] exp = { 2, 2, 3 };
        assertArrayEquals(exp, jumpGame.maxValue(nums));
    }

    @Test
    public void maxValueTest2() {
        JumpGame jumpGame = new JumpGame();
        int[] nums = { 2, 1, 3 };
        int[] exp = { 2, 2, 3 };
        assertArrayEquals(exp, jumpGame.maxValue(nums));
    }

}
