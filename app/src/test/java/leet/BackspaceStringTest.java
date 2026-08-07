package leet;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class BackspaceStringTest {
    @Test
    public void backSpaceTest1() {
        BackspaceStringCom spaceTest = new BackspaceStringCom();
        String s = "ab#c";
        String t = "ad#c";
        assertTrue(spaceTest.backspaceCompare(s, t));
    }

    @Test
    public void backSpaceTest2() {
        BackspaceStringCom spaceTest = new BackspaceStringCom();
        String s = "ab##";
        String t = "c#d#";
        assertTrue(spaceTest.backspaceCompare(s, t));
    }

    @Test
    public void backSpaceTest3() {
        BackspaceStringCom spaceTest = new BackspaceStringCom();
        String s = "a#c";
        String t = "b";
        assertFalse(spaceTest.backspaceCompare(s, t));
    }

    @Test
    public void backSpaceTest4() {
        BackspaceStringCom spaceTest = new BackspaceStringCom();
        String s = "xywrrmp";
        String t = "xywrrm#p";
        assertFalse(spaceTest.backspaceCompare(s, t));
    }

    @Test
    public void backSpaceTest5() {
        BackspaceStringCom spaceTest = new BackspaceStringCom();
        String s = "xywrrmp";
        String t = "xywrrmu#p";
        assertTrue(spaceTest.backspaceCompare(s, t));
    }

}
