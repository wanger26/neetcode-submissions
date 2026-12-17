class Solution {
    private static int[][] DIRECTIONS =
        new int[][] {{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 0}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};

    public int cherryPickup(int[][] grid) {
        // Time: O(n^2*m)
        // Space: O(n^2*m)
        int n = grid.length;
        int m = grid[0].length;

        int[][][] memo = new int[m][m][n];
        for (int[][] bySecondCol : memo) {
            for (int[] byRow : bySecondCol) {
                Arrays.fill(byRow, -1);
            }
        }
        return backtracking(grid, 0, grid[0].length - 1, 0, memo);
    }

    private int backtracking(int[][] grid, int robot1Col, int robot2Col, int row, int[][][] memo) {
        if (row == grid.length) {
            return 0;
        } else if (memo[robot1Col][robot2Col][row] != -1) {
            return memo[robot1Col][robot2Col][row];
        }

        int result = grid[row][robot1Col];
        if (robot1Col != robot2Col) {
            result += grid[row][robot2Col];
        }

        int bestMoveResult = 0;

        for (int[] direction : DIRECTIONS) {
            int nextRobot1Col = robot1Col + direction[0];
            int nextRobot2Col = robot2Col + direction[1];
            if (nextRobot1Col >= 0 && nextRobot1Col < grid[row].length && nextRobot2Col >= 0
                && nextRobot2Col < grid[row].length) {
                bestMoveResult = Math.max(bestMoveResult,
                    backtracking(grid, nextRobot1Col, nextRobot2Col, row + 1, memo));
            }
        }

        memo[robot1Col][robot2Col][row] = bestMoveResult + result;

        return memo[robot1Col][robot2Col][row];
    }
}
