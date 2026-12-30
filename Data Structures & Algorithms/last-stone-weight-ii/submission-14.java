class Solution {
    public int lastStoneWeightII(int[] stones) {
        int n = stones.length;

        int sum = 0;
        for (int stone : stones) {
            sum += stone;
        }

        int target = sum / 2;
        int[][] memo = new int[n][target + 1];
        for (int i = 0; i < n; i++) {
            Arrays.fill(memo[i], -1);
        }

        return sum - 2 * dp(stones, 0, 0, target, memo);
    }

    private int dp(int[] stones, int index, int currentSum, int target, int[][] memo) {
        if (index == stones.length) {
            return currentSum;
        } else if (memo[index][currentSum] != -1) {
            return memo[index][currentSum];
        }

        int result = 0;
        // Option 1: Include current stone
        if (currentSum + stones[index] <= target) {
            result = dp(stones, index + 1, currentSum + stones[index], target, memo);
        }

        // Option 2: Do not include current stone
        result = Math.max(result, dp(stones, index + 1, currentSum, target, memo));

        memo[index][currentSum] = result;

        return result;
    }
}