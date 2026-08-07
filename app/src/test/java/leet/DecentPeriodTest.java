package leet;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class DecentPeriodTest {
    @Test
    public void decentTest1() {
        DecentPeriod desTest = new DecentPeriod();
        int[] prices = { 3, 2, 1, 4 };
        assertEquals(7, desTest.getDescentPeriods(prices));
    }

    @Test
    public void decentTest2() {
        DecentPeriod desTest = new DecentPeriod();
        int[] prices = { 8, 6, 7, 7 };
        assertEquals(4, desTest.getDescentPeriods(prices));
    }

    @Test
    public void decentTest3() {
        DecentPeriod desTest = new DecentPeriod();
        int[] prices = { 1 };
        assertEquals(1, desTest.getDescentPeriods(prices));
    }

    @Test
    public void decentTest4() {
        DecentPeriod desTest = new DecentPeriod();
        int[] prices = { 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 4, 3, 10, 9, 8, 7 };
        assertEquals(68, desTest.getDescentPeriods(prices));
    }
}
