package problems;

import java.util.*;

public class Problem40CombinationSum2 {

    private void backTrack(int []nums, int i, int target, int currentSum, List<Integer> current, List<List<Integer>> result) {
        if (currentSum==target) {
            result.add(new ArrayList<>(current));
            return;
        }
        if (currentSum>target || i==nums.length) {
            return;
        }
        current.add(nums[i]);
        backTrack(nums, i+1, target, currentSum+nums[i], current, result);
        current.remove(current.size()-1);
        i++;
        while(i<nums.length && nums[i]==nums[i-1]) {
            i++;
        }
        backTrack(nums, i, target, currentSum, current, result);
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        backTrack(candidates, 0, target, 0, new ArrayList<>(), result);
        return result;
    }

    /**
    nums=[1,2,2,4,5,6,9]
    */
}
