package leet;

import java.util.ArrayList;
import java.util.List;

public class LeetEasyWarmup {
    public boolean divisorGame(int n) {
        return (n % 2) == 0 ? true : false;
    }

    public int tribonacci(int n) {
        int[] trib = new int[Math.max(n + 1, 3)];
        trib[0] = 0;
        trib[1] = 1;
        trib[2] = 1;
        for (int i = 3; i <= n; i++) {
            trib[i] = trib[i - 1] + trib[i - 2] + trib[i - 3];
        }
        return trib[n];
    }

    public int maximumDifference(int[] nums) {
        /*
         * Given a 0-indexed integer array nums of size n, find the maximum difference
         * between nums[i] and nums[j] (i.e., nums[j] - nums[i]), such that 0 <= i < j <
         * n and nums[i] < nums[j].
         * 
         * Return the maximum difference. If no such i and j exists, return -1.
         */
        int maxDiff = -1;
        int min = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int currDiff = nums[i] - min;
            if (currDiff > maxDiff) {
                maxDiff = currDiff;
            }
            if (nums[i] < min) {
                min = nums[i];
            }
        }
        return maxDiff > 0 ? maxDiff : -1;
    }

    public int[] resultArray(int[] nums) {
        /*
         * You are given a 1-indexed array of distinct integers nums of length n.
         * 
         * You need to distribute all the elements of nums between two arrays arr1 and
         * arr2 using n operations. In the first operation, append nums[1] to arr1. In
         * the second operation, append nums[2] to arr2. Afterwards, in the ith
         * operation:
         * 
         * If the last element of arr1 is greater than the last element of arr2, append
         * nums[i] to arr1. Otherwise, append nums[i] to arr2.
         * 
         * The array result is formed by concatenating the arrays arr1 and arr2. For
         * example, if arr1 == [1,2,3] and arr2 == [4,5,6], then result = [1,2,3,4,5,6].
         * 
         * Return the array result.
         */
        int[] result = new int[nums.length];
        ArrayList<Integer> arr2 = new ArrayList<Integer>();
        int count1 = 0;
        result[count1] = nums[0];
        arr2.add(nums[1]);
        for (int i = 2; i < nums.length; i++) {
            if (result[count1] > arr2.get(arr2.size() - 1)) {
                count1++;
                result[count1] = nums[i];
            } else {
                arr2.add(nums[i]);
            }
        }

        for (int i = 0; i < arr2.size(); i++) {
            result[count1 + i + 1] = arr2.get(i);
        }
        return result;
    }

    /**
     * You are given an array of integers nums and an integer target, return indices
     * of the two numbers such that they add up to target.
     * 
     * You may assume that each input would have exactly one solution, and you may
     * not use the same element twice.
     * 
     * You can return the answer in any order.
     * 
     * @param nums   Array of candidate numbers
     * @param target targed number
     * @return array of indexes of target number parts
     * 
     */
    public int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (target - nums[j] == nums[i]) {
                    return new int[] { i, j };
                }
            }
        }
        return null;
    }

}
