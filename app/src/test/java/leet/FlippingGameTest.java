package leet;

import org.junit.Test;
import static org.junit.Assert.*;

public class FlippingGameTest {

    @Test
    public void findSmallestGoodNumberTest1() {
        FlippingGame flipGame = new FlippingGame();
        int fronts[] = { 1, 2, 4, 4, 7 };
        int backs[] = { 1, 3, 4, 1, 3 };
        assertEquals(2, flipGame.findSmallestGoodNumber(fronts, backs));
    }

    @Test
    public void findSmallestGoodNumberTest2() {
        FlippingGame flipGame = new FlippingGame();
        int fronts[] = { 1 };
        int backs[] = { 1 };
        assertEquals(0, flipGame.findSmallestGoodNumber(fronts, backs));
    }

}
