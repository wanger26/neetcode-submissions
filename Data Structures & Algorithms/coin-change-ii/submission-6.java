class Solution {
    public int change(int amount, int[] coins) {

        // Time: O(c*a)
        // Space: O(c*a)
        int[][] memo = new int[coins.length][amount+1];
        for(int i = 0; i < coins.length; i++) {
            Arrays.fill(memo[i], -1);
        }

        return dp(0, amount, coins, memo);
    }

    private int dp(int index, int amount, int[] coins, int[][] memo) {
        if(amount == 0) {
            return 1;
        } else if (amount < 0 || index == coins.length) {
            return 0;
        } else if (memo[index][amount] != -1) {
            return memo[index][amount];
        }

        // Option 1: Use current
        int result = dp(index, amount - coins[index], coins, memo);

        // Option 2: Do not use current
        result += dp(index + 1, amount, coins, memo);

        memo[index][amount] = result;
        return result;
    }
}
