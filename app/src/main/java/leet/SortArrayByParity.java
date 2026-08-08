package leet;

public class SortArrayByParity {
    public int[] sortArrayByParityII(int[] nums) {
        /*
         * Given an array of integers nums, half of the integers in nums are odd, and
         * the other half are even.
         * 
         * Sort the array so that whenever nums[i] is odd, i is odd, and whenever
         * nums[i] is even, i is even.
         * 
         * Return any answer array that satisfies this condition.
         */

        int odd = 1;
        for (int even = 0; even < nums.length; even += 2) {
            if (!isEaven(nums[even])) {
                while (!isEaven(nums[odd])) {
                    odd += 2;
                }
                int tempEven = nums[odd];
                nums[odd] = nums[even];
                nums[even] = tempEven;
                odd += 2;
            }
        }
        return nums;
    }

    private boolean isEaven(int num) {
        return num % 2 == 0;
    }
}
