package leet;

import java.util.HashMap;
import java.util.HashSet;

public class JumpGame {

    HashMap<Integer, Integer> cache = new HashMap<>();
    HashSet<Integer> visiting = new HashSet<>();
 
    public int[] maxValue(int[] nums) {
        int[] max = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            max[i] = findMax(i, nums);
        }
        return max;
    }

    public int findMax(int i, int[] nums) {
        if (cache.containsKey(i)) {
            return cache.get(i);
        }
        visiting.add(i);
        int max = nums[i];

        // 4. Find all possible jumps
        for (int j = 0; j < nums.length; j++) {
            if ((j > i && nums[j] < nums[i]) || (j < i && nums[j] > nums[i])) {
                if (visiting.contains(j)) {
                    max = Math.max(max, nums[j]);
                    continue;
                }
                int result = findMax(j, nums);
                max = Math.max(max, result);
            }
        }
        visiting.remove(i);
        cache.put(i, max);
        return max;
    }
}
