class Solution {
    public int maxValueOfCoins(int[][] piles, int k) {
        // Time: O(k*n)
        // SpaceL O(k*n)
        int[][] memo = new int[piles.length][k+1];
        for(int i = 0; i < piles.length; i++) {
            Arrays.fill(memo[i], -1);
        }

        return dp(piles, 0, k, memo);
    }

    private int dp(int[][] piles, int index, int k, int[][] memo) {
        if(k == 0 || index == piles.length) {
            return 0;
        } else if(memo[index][k] != -1) {
            return memo[index][k];
        }

        int sum = 0;
        int result = 0;
        for(int i = 0; i < piles[index].length && i < k; i++) {
            // Option 1: Use current pile
            sum += piles[index][i];
            result = Math.max(result, sum + dp(piles, index + 1, k - (i + 1), memo));
        }

        // Option 2: Do not use current pile
        result = Math.max(result, dp(piles, index + 1, k, memo));

        memo[index][k] = result;
        return result;
    }
}
