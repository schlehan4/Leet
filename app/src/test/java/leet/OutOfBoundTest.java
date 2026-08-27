package leet;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class OutOfBoundTest {
    @Test
    public void boundTest1() {
        OutOfBoundPath pathFinder = new OutOfBoundPath();
        int m = 2;
        int n = 2;
        int startRow = 0;
        int startCol = 0;
        int maxStep = 2;
        assertEquals(6, pathFinder.findPaths(m, n, maxStep, startRow, startCol));
    }

    @Test
    public void boundTest2() {
        OutOfBoundPath pathFinder = new OutOfBoundPath();
        int m = 36;
        int n = 5;
        int startRow = 15;
        int startCol = 3;
        int maxStep = 50;
        assertEquals(390153306, pathFinder.findPaths(m, n, maxStep, startRow, startCol));
    }

}
