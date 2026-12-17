class Solution {

    public int getMaximumGold(int[][] grid) {

        // Time: O(k* 3^(k)) where k is the number of postive numbers
        // Space: O(k + m*n)
        int n = grid.length;
        int m = grid[0].length;

        boolean[][] visited = new boolean[n][m];

        int result = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[i][j] != 0) {
                    result = Math.max(result, backtracking(grid, i, j, visited));
                }
            }
        }

        return result;

    }

    private int backtracking(int[][] grid, int i, int j, boolean[][] visited) {
        if(i < 0 || i == grid.length || j < 0 || j == grid[0].length || grid[i][j] == 0 || visited[i][j]) {
            return 0;
        }

        visited[i][j] = true;

        // Option 1: Up
        int nextMoveScore = backtracking(grid, i-1, j, visited);

        // Option 2: Down
        nextMoveScore = Math.max(nextMoveScore, backtracking(grid, i+1, j, visited));

        // Option 3: Left
        nextMoveScore = Math.max(nextMoveScore, backtracking(grid, i, j - 1, visited));

        // Option 4: Right
        nextMoveScore = Math.max(nextMoveScore, backtracking(grid, i, j + 1, visited));

        visited[i][j] = false;

        return grid[i][j] + nextMoveScore;
    }
}
