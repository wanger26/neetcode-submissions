class Solution {
    public int minPathSum(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[][] memo = new int[n][m];
        for(int i = 0; i < n; i++) {
            Arrays.fill(memo[i], -1);
        }

        return dp(grid, 0, 0, memo);
    }


    private int dp(int[][] grid, int i, int j, int[][] memo) {
        if(i == grid.length - 1 && j == grid[0].length - 1) {
            return grid[i][j];
        } else if (i == grid.length || j == grid[0].length) {
            return Integer.MAX_VALUE;
        } else if (memo[i][j] != -1) {
            return memo[i][j];
        }

        int down = dp(grid, i + 1, j, memo);
        int right = dp(grid, i, j + 1, memo);

        int result = grid[i][j] + Math.min(down, right);
        memo[i][j] = result;

        return result;
    }
}