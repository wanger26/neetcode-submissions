class Solution {
    public int minimumMountainRemovals(int[] nums) {
        int n = nums.length;

        int[] longestIncreasingSequence = new int[n];
        int[] longestDecreasingSequence = new int[n];

        int longestMountain = 0;
        for(int peak = 1; peak < n - 1; peak++) {
            int increasing = dpIncreasing(nums, peak, longestIncreasingSequence);
            int decreasing = dpDecreasing(nums, peak, longestDecreasingSequence);

            if(increasing > 1 && decreasing > 1) {
                longestMountain = Math.max(longestMountain, increasing + decreasing - 1);
            }
        }

        return n - longestMountain;
    }

    private int dpIncreasing(int[] nums, int index, int[] memo) {

        if(memo[index] != 0) {
            return memo[index];
        }

        int result = 1;
        for(int i = index - 1; i >= 0; i--) {
            if(nums[i] < nums[index]) {
                result = Math.max(result, 1 + dpIncreasing(nums, i, memo));
            }
        }

        memo[index] = result;

        return result;
    }

    
    private int dpDecreasing(int[] nums, int index, int[] memo) {

        if(memo[index] != 0) {
            return memo[index];
        }

        int result = 1;
        for(int i = index + 1; i < nums.length; i++) {
            if(nums[index] > nums[i]) {
                result = Math.max(result, 1 + dpDecreasing(nums, i, memo));
            }
        }

        memo[index] = result;
        return result;
    }
}
