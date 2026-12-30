package problems;

public class Problem33SearchInRotatedSortedArray {

    int findPivotIndex(int[] nums) {
        int pivotIndex = 0;
        int low = 0, high = nums.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (nums[mid] <= nums[high]) {
                if (nums[mid] <= nums[pivotIndex]) {
                    pivotIndex = mid;
                }
                high = mid - 1;
            } else {
                if (nums[high] <= nums[pivotIndex]) {
                    pivotIndex = high;
                }
                low = mid + 1;
            }
        }
        return pivotIndex;
    }

    private int performBinarySearch(int[] nums, int target, int low, int high) {
        while (low <= high) {
            int mid = (low + high) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public int search(int[] nums, int target) {
        int pivotIndex = findPivotIndex(nums);
        if (target >= nums[pivotIndex] && target <= nums[nums.length - 1]) {
            return performBinarySearch(nums, target, pivotIndex, nums.length - 1);
        } else {
            return performBinarySearch(nums, target, 0, pivotIndex - 1);
        }
    }


    public int searchWithoutPivotLocation(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (nums[mid] == target) {
                return mid;
            }

            if (nums[low] <= nums[mid]) {
                if (target > nums[mid] || target < nums[low]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            } else {
                if (target < nums[mid] || target > nums[high]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
        }
        return -1;
    }
}
