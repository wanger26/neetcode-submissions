class Solution {
    public int minimumMountainRemovals(int[] nums) {
        int n = nums.length;

        int[] increasingMemo = new int[n];
        int[] decreasingMemo = new int[n];

        int result = 0;
        for (int peak = 1; peak < n - 1; peak++) {
            int longestIncreasingEndingAtPeak = lisEndingAtIndex(nums, peak, increasingMemo);
            int longestDecreasingEndingAtPeak = ldsStartingAtIndex(nums, peak, decreasingMemo);
            if (longestIncreasingEndingAtPeak > 1 && longestDecreasingEndingAtPeak > 1) {
                result = Math.max(
                    result, longestIncreasingEndingAtPeak + longestDecreasingEndingAtPeak - 1);
            }
        }

        return n - result;
    }

    private int lisEndingAtIndex(int[] nums, int index, int[] memo) {
        if (memo[index] != 0) {
            return memo[index];
        }

        int result = 1;
        for (int i = index; i >= 0; i--) {
            if (nums[i] < nums[index]) {
                result = Math.max(result, 1 + lisEndingAtIndex(nums, i, memo));
            }
        }

        memo[index] = result;
        return result;
    }

    private int ldsStartingAtIndex(int[] nums, int index, int[] memo) {
        if (memo[index] != 0) {
            return memo[index];
        }

        int result = 1;
        for (int i = index; i < nums.length; i++) {
            if (nums[i] < nums[index]) {
                result = Math.max(result, 1 + ldsStartingAtIndex(nums, i, memo));
            }
        }

        memo[index] = result;
        return result;
    }
}
