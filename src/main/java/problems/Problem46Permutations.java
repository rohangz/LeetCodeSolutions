package problems;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Problem46Permutations {

    private void createPermutations(int[] nums, HashSet<Integer> set, List<Integer> currentList, List<List<Integer>> result) {
        if (currentList.size() == nums.length) {
            result.add(currentList);
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (!set.contains(i)) {
                set.add(i);
                List<Integer> newList = new ArrayList<>(currentList);
                newList.add(nums[i]);
                createPermutations(nums, set, newList, result);
                set.remove(i);
            }
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        createPermutations(nums, new HashSet<>(), new ArrayList<>(), result);
        return result;
    }
}