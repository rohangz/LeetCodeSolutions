package problems;

import java.util.HashMap;

public class Problem169MajorityElement {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int majority = nums[0];
        for (int n: nums) {
            int count = map.get(n) == null ? 1 : (map.get(n) + 1);
            map.put(n, count);
            if (count > nums.length/2) {
                majority = n;
            }
        }
        return majority;
    }
}
