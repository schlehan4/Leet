package leet;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class MaxSumDivThreeTest {
    @Test
    public void sumTest1(){
        MaxSumDivThree sumTest = new MaxSumDivThree();
        int[] nums= {3,6,5,1,8};
        assertEquals(18,sumTest.maxSumDivThree(nums));
    }
    
    @Test
    public void sumTest2(){
        MaxSumDivThree sumTest = new MaxSumDivThree();
        int[] nums= { 4};
        assertEquals(0,sumTest.maxSumDivThree(nums));
    }

    @Test
    public void sumTest3(){
        MaxSumDivThree sumTest = new MaxSumDivThree();
        int[] nums= {1,2,3,4,4};
        assertEquals(12,sumTest.maxSumDivThree(nums));
    }
}
