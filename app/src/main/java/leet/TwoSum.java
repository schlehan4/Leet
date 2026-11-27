package leet;

import java.util.HashMap;
import java.util.HashSet;

public class TwoSum {
    /**
     * You are given an array of integers nums and an integer target, return indices
     * of the two numbers such that they add up to target.
     * 
     * You may assume that each input would have exactly one solution, and you may
     * not use the same element twice.
     * 
     * You can return the answer in any order.
     * 
     * @param nums
     * @param target
     * @return
     */
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> idx = new HashMap<Integer, Integer>();

        for (int i = 0; i < nums.length; i++) {
            int key = target - nums[i];
            if (idx.containsKey(key)) {
                return new int[] { idx.get(key), i };
            } else {
                idx.put(nums[i], i);
            }
        }
        return null;
    }
}
