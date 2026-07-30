package leet;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class StockGameTest {
    @Test
    public void singletest() {
        StockGame stTest = new StockGame();
        int[] arr = { 7, 1, 5, 3, 6, 4 };
        assertEquals(5, stTest.maxProfitsingle(arr));
    }

}
