class Solution {
    public int islandPerimeter(int[][] grid) {
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] == 1) {
                    return dfs(grid, i, j, new boolean[grid.length][grid[0].length]);
                }
            }
        }

        return 0;
    }

    private int dfs(int[][] grid, int i, int j, boolean[][] visited) {
        if (i < 0 || j < 0 || i == grid.length || j == grid[0].length || grid[i][j] == 0) {
            return 1;
        } else if (visited[i][j]) {
            return 0;
        }

        visited[i][j] = true;
        int result = dfs(grid, i - 1, j, visited);
        result += dfs(grid, i + 1, j, visited);
        result += dfs(grid, i, j - 1, visited);
        result += dfs(grid, i, j + 1, visited);

        return result;
    }
}