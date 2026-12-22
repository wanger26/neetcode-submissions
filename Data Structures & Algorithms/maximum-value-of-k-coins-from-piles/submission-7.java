class Solution {
    public int maxValueOfCoins(int[][] piles, int k) {
        return dp(piles, 0, k, new int[piles.length][k+1]);
    }

    private int dp(int[][] piles, int index, int k, int[][] memo) {
        if(index == piles.length || k == 0) {
            return 0;
        } else if (memo[index][k] != 0) {
            return memo[index][k];
        }

        int result = 0;
        int sum = 0;

        // Option 1: Use current pile
        for(int i = 0; i < piles[index].length && i < k; i++) {
            sum += piles[index][i];
            result = Math.max(result, sum + dp(piles, index + 1, k - i - 1, memo));
        }

        // Option 2: Do not use current pile
        result = Math.max(result, dp(piles, index + 1, k, memo));

        memo[index][k] = result;

        return result;
    }
}
