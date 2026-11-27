package leet;

public class SumAndMultiply {
    /**
     * You are given an integer n.
     * 
     * Form a new integer x by concatenating all the non-zero digits of n in their
     * original order. If there are no non-zero digits, x = 0.
     * 
     * Let sum be the sum of digits in x.
     * 
     * Return an integer representing the value of x * sum.
     * 
     * @param n
     * @return
     */
    public long sumAndMultiply(int n) {
        int sum = 0;
        int x= 0;
        int i=0;
        while(n>0){
            int lastDigit= n%10;
            sum += lastDigit;
            x+=Math.pow(10,i)*lastDigit;
            n=n/10;
            if(lastDigit>0){
                i++;
            }
        }
        return x*sum;
    }
}
