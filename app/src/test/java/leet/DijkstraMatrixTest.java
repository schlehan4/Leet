package leet;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class DijkstraMatrixTest {
    @Test
    public void searchMaximumPathPosIntOnlyTest1() {
        DijkstraMatrix dmTest = new DijkstraMatrix();
        int[][] matrix = { { 1, 2 }, { 3, 4 } };
        assertEquals(12, dmTest.searchMaximumPathPosIntOnly(matrix));
    }

    @Test
    public void searchMaximumPathPosIntOnlyTest2() {
        DijkstraMatrix dmTest = new DijkstraMatrix();
        int[][] matrix = { { 1, 5 }, { 2, 3 } };
        assertEquals(15, dmTest.searchMaximumPathPosIntOnly(matrix));
    }

    @Test
    public void searchMaximumPathPosIntOnlyTest3() {
        DijkstraMatrix dmTest = new DijkstraMatrix();
        int[][] matrix = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        assertEquals(2016, dmTest.searchMaximumPathPosIntOnly(matrix));
    }

    @Test
    public void searchMaximumPathPosIntOnlyTest4() {
        DijkstraMatrix dmTest = new DijkstraMatrix();
        int[][] matrix = { { 2, 2, 2 }, { 2, 2, 2 } };
        assertEquals(16, dmTest.searchMaximumPathPosIntOnly(matrix));
    }

    @Test
    public void searchMaximumPathPosIntOnlyTest5() {
        DijkstraMatrix dmTest = new DijkstraMatrix();
        int[][] matrix = { { 5 } };
        assertEquals(5, dmTest.searchMaximumPathPosIntOnly(matrix));
    }

    @Test
    public void searchMaxPathTest1() {
        DijkstraMatrix dmTest = new DijkstraMatrix();
        int[][] matrix = { { 5 } };
        assertEquals(5, dmTest.searchMaxPath(matrix));
    }

    @Test
    public void searchMaxPathTest2() {
        DijkstraMatrix dmTest = new DijkstraMatrix();
        int[][] matrix = { { -5 } };
        assertEquals(-1, dmTest.searchMaxPath(matrix));
    }

    @Test
    public void searchMaxPathTest3() {
        DijkstraMatrix dmTest = new DijkstraMatrix();
        int[][] matrix = { { 1, -2 }, { 3, 4 } };
        assertEquals(12, dmTest.searchMaxPath(matrix));
    }

    @Test
    public void searchMaxPathTest4() {
        DijkstraMatrix dmTest = new DijkstraMatrix();
        int[][] matrix = { { 1, -2 }, { -3, 4 } };
        assertEquals(-1, dmTest.searchMaxPath(matrix));
    }

    @Test
    public void searchMaxPathTest5() {
        DijkstraMatrix dmTest = new DijkstraMatrix();
        int[][] matrix = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        assertEquals(2016, dmTest.searchMaxPath(matrix));
    }

    @Test
    public void searchMaxPathTest6() {
        DijkstraMatrix dmTest = new DijkstraMatrix();
        int[][] matrix = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, -9 } };
        assertEquals(-1, dmTest.searchMaxPath(matrix));
    }

}
