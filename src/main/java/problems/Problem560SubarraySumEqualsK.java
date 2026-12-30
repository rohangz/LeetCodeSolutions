package problems;

import java.util.*;

public class Problem560SubarraySumEqualsK {

    public int subarraySum(int[] nums, int k) {
        int result = 0;
        HashMap<Integer, Set<Integer>> sumMap = new HashMap<>();
        Set<Integer> firstSet = new HashSet<>();
        firstSet.add(-1);
        sumMap.put(0, firstSet);
        int currentSum = 0;
        for (int i = 0; i < nums.length; i++) {
            int n = nums[i];
            currentSum = currentSum + n;
            int need = currentSum - k;
            Set<Integer> needSet = sumMap.get(need);
            if (needSet != null) {
                result = result + needSet.size();
            }
            Set<Integer> currentSumSet = sumMap.get(currentSum);
            if (currentSumSet == null) {
                currentSumSet = new HashSet<>();
                sumMap.put(currentSum, currentSumSet);
            }
            currentSumSet.add(i);
        }
        return result;
    }

}
