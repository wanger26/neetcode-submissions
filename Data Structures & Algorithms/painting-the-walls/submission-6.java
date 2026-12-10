class Solution {
    public int paintWalls(int[] cost, int[] time) {
        return dp(cost, time, 0, cost.length, new int[cost.length][cost.length+1]);
    }

    private int dp(int[] cost, int[] time, int index, int wallsLeft, int[][] memo) {
        if(wallsLeft <= 0) {
            return 0;
        } else if(index == cost.length) {
            return Integer.MAX_VALUE;
        } else if(memo[index][wallsLeft] != 0) {
            return memo[index][wallsLeft];
        }

        int result = Integer.MAX_VALUE;

        // Option 1: Paint this wall
        int totalCostIfPaintingWall = dp(cost, time, index + 1, wallsLeft - time[index] - 1, memo);
        if(totalCostIfPaintingWall != Integer.MAX_VALUE) {
            result = cost[index] + totalCostIfPaintingWall;
        }


        // Option 2: Do not paint this wall
        result = Math.min(result, dp(cost, time, index+1, wallsLeft, memo));

        memo[index][wallsLeft] = result;
        return result;
    }
}
