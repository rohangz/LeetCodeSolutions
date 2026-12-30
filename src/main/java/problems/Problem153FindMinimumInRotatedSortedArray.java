package problems;

public class Problem153FindMinimumInRotatedSortedArray {

    public int findMin(int[] nums) {
        int min = nums[0];
        int low = 0, high = nums.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (nums[mid] <= nums[high]) {
                min = Math.min(min, nums[mid]);
                high = mid - 1;
            } else {
                min = Math.min(min, nums[high]);
                low = mid + 1;
            }
        }
        return min;
    }
}
