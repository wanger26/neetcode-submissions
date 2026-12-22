class Solution {
    public int paintWalls(int[] cost, int[] time) {
        int walls = cost.length;
        return dp(cost, time, 0, walls, new int[walls][walls+1]);
    }

    private int dp(int[] cost, int[] time, int index, int wallsLeft, int[][] memo) {
        if(wallsLeft <= 0) {
            return 0;
        } else if (index == cost.length) {
            return Integer.MAX_VALUE;
        } else if (memo[index][wallsLeft] != 0) {
            return memo[index][wallsLeft];
        }

        // Option 1: Paint current wall
        int paintingWall = dp(cost, time, index + 1, wallsLeft - 1 - time[index], memo);
        if(paintingWall != Integer.MAX_VALUE) {
            paintingWall += cost[index];
        }

        int notPaintingWall = dp(cost, time, index + 1, wallsLeft, memo);

        memo[index][wallsLeft] = Math.min(paintingWall, notPaintingWall);
        return memo[index][wallsLeft];
    }
}
