class Solution {
    public int maxCoins(int[] nums) {

        // Time: O(n^3)
        // Space: O(n^2)
        int n = nums.length;
        int[] newNums = new int[n+2];
        for(int i = 0; i < n; i++) {
            newNums[i+1] = nums[i];
        }
        newNums[0] = 1;
        newNums[n+1] = 1;

        int[][] memo = new int[n+2][n+2];
        for(int i = 0; i < n+2; i++) {
            Arrays.fill(memo[i], -1);
        }

        return dp(newNums, 1, n, memo);
    }


    private int dp(int[] nums, int left, int right, int[][] memo) {
        if(left > right) {
            return 0;
        } else if(memo[left][right] != -1) {
            return memo[left][right];
        }

        int result = 0;
        for(int i = left; i <= right; i++) {
            int coins = nums[left-1] * nums[i] * nums[right+1];
            result = Math.max(result, dp(nums, left, i - 1, memo) + coins + dp(nums, i + 1, right, memo));
        }

        memo[left][right] = result;

        return result;
    }
}
