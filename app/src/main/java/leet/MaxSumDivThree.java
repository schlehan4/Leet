package leet;

public class MaxSumDivThree {
    /*
     * Given an integer array nums, return the maximum possible sum of elements of
     * the array such that it is divisible by three.
     * 
     * Represent the state as DP[pos][mod]: maximum possible sum starting in the
     * position "pos" in the array where the current sum modulo 3 is equal to mod.
     */
    public int maxSumDivThree(int[] nums) {
        int[][] dp = new int[nums.length][3];

        for (int i = 0; i < nums.length; i++) {
            switch (nums[i] % 3) {
                case 0:
                    if (i == 0) {
                        dp[i][0] = nums[i];
                        dp[i][1] = 0;
                        dp[i][2] = 0;
                    } else {
                        for(int j=0;j<3;j++){
                            
                        }
                        dp[i][0] = dp[i - 1][0] + nums[i];
                        dp[i][1] = dp[i - 1][1] + nums[i];
                        dp[i][2] = dp[i - 1][2] + nums[i];
                    }
                    break;
                case 1:
                    if (i == 0) {
                        dp[i][0] = 0;
                        dp[i][1] = nums[i];
                        dp[i][2] = 0;
                    } else {
                        dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][2] + nums[i]);
                        dp[i][1] = Math.max(dp[i - 1][1], dp[i - 1][0] + nums[i]);
                        dp[i][2] = Math.max(dp[i - 1][2], dp[i - 1][1] + nums[i]);
                    }
                    break;
                case 2:
                    if (i == 0) {
                        dp[i][0] = 0;
                        dp[i][1] = 0;
                        dp[i][2] = nums[i];
                    } else {
                        dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][1] + nums[i]);
                        dp[i][1] = Math.max(dp[i - 1][1], dp[i - 1][2] + nums[i]);
                        dp[i][2] = Math.max(dp[i - 1][2], dp[i - 1][0] + nums[i]);
                    }
                    break;
                default:
                    break;
            }
        }
        return dp[nums.length-1][0];
    }
}
