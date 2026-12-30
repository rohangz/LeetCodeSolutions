package problems;

public class Problem875KokoEatingBananas {
    private int findMax(int[] arr) {
        int max = arr[0];
        for (int item : arr) {
            max = Math.max(item, max);
        }
        return max;
    }

    private long calculateHours(int[] piles, int k) {
        long hours = 0;
        for (int p : piles) {
            hours += (long) Math.ceil((double) p / k);
        }
        return hours;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int end = findMax(piles);
        int start = 1;
        int minK = end;
        while (start <= end) {
            int mid = start + ((end - start) / 2);
            long timeTaken = calculateHours(piles, mid);
            if (timeTaken > h) {
                start = mid + 1;
            } else {
                minK = Math.min(minK, mid);
                end = mid - 1;
            }
        }
        return minK;
    }
}
