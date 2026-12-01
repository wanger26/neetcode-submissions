class Solution {
    public int maxProfit(int[] prices) {
        return dp(prices, 0, 0, new Integer[prices.length][2]);
    }

    private int dp(int[] prices, int index, int neetCoinOwned, Integer[][] memo) {
        if(index >= prices.length) {
            return 0;
        } else if (memo[index][neetCoinOwned] != null) {
            return memo[index][neetCoinOwned];
        }

        int profit = 0;
        // Option 1: Buy/Sell stock
        if(neetCoinOwned == 0) {
            profit = dp(prices, index + 1, 1, memo) - prices[index];
        } else {
            profit = dp(prices, index + 2, 0, memo) + prices[index];
        }

        // Option 2: Do nothing
        profit = Math.max(profit, dp(prices, index + 1, neetCoinOwned, memo));

        memo[index][neetCoinOwned] = profit;
        return profit;
    }
}
