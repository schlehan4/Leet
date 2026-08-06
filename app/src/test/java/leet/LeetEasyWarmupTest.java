package leet;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class LeetEasyWarmupTest {
    @Test
    public void tribonnacciTest1(){
        LeetEasyWarmup tribTest = new LeetEasyWarmup();
        assertEquals(4, tribTest.tribonacci(4));
    }    

    @Test
    public void tribonnacciTest2(){
        LeetEasyWarmup tribTest = new LeetEasyWarmup();
        assertEquals(1389537, tribTest.tribonacci(25));
    }  
}
