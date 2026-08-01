package leet;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class JumpGame2ndTest {
    @Test
    public void jumpTest1() {
        JumpGame2nd jgTest = new JumpGame2nd();
        String s = "011010";
        int minJump = 2;
        int maxJump = 3;
        assertTrue(jgTest.canReach(s, minJump, maxJump));
    }

    @Test
    public void jumpTest2() {
        JumpGame2nd jgTest = new JumpGame2nd();
        String s = "01101110";
        int minJump = 2;
        int maxJump = 3;
        assertFalse(jgTest.canReach(s, minJump, maxJump));
    }
}
