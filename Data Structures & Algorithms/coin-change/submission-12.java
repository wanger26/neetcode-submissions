class Solution {
    public int coinChange(int[] coins, int amount) {
        // Time: O(a*n) where a is the amount and n is the number of coins
        // Space: O(a)
        int result = dp(coins, amount, new int[amount+1]);
        return result == Integer.MAX_VALUE ? -1 : result;
    }

    private int dp(int[] coins, int amount, int[] memo) {
        if(amount == 0) {
            return 0;
        } else if (amount < 0) {
            return Integer.MAX_VALUE;
        } else if (memo[amount] != 0) {
            return memo[amount];
        }

        int result = Integer.MAX_VALUE;
        for(int i = coins.length - 1; i >= 0; i--) {
            if(coins[i] > amount) {
                continue;
            }

            int coinsNeeded = dp(coins, amount - coins[i], memo);
            if(coinsNeeded == Integer.MAX_VALUE) {
                continue;
            }
            result = Math.min(result, 1 + coinsNeeded);
        }

        memo[amount] = result;
        return result;
    }
}
