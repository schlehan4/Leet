package leet;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class SumAndMultiplyTest {
    @Test
    public void sumAndMultTest() {
        SumAndMultiply sm = new SumAndMultiply();
        int n = 10203004;
        long exp = 12340;
        assertEquals(exp, sm.sumAndMultiply(n));
    }

}
