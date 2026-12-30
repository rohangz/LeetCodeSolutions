package problems;

import java.util.*;

public class Problem90Subsets2 {
    private void backTrack(int []nums, int i, List<Integer> current, List<List<Integer>> result) {
        if (i==nums.length) {
            return;
        }      
        current.add(nums[i]);
        result.add(new ArrayList<>(current));
        backTrack(nums, i+1, current, result);
        current.remove(current.size()-1);
        i++;
        while(i<nums.length && nums[i]==nums[i-1]) {
            i++;
        }
        backTrack(nums, i, current, result);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>());
        backTrack(nums, 0, new ArrayList<>(), result);
        return result;
    }
}
