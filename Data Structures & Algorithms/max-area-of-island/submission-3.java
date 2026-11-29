class Solution {
    public int maxAreaOfIsland(int[][] grid) {

        // Time: O(n*m)
        // Space: O(n*m)
        int n = grid.length;
        int m = grid[0].length;
        int result = 0;
        boolean[][] visited = new boolean[n][m];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(!visited[i][j] && grid[i][j] == 1) {
                    result = Math.max(result, dfs(grid, i, j, visited));
                }
            }
        } 

        return result;
    }

    private int dfs(int[][] grid, int i, int j, boolean[][] visited) {
        if(i < 0 || j < 0 || i == grid.length || j == grid[0].length || visited[i][j] || grid[i][j] != 1) {
            return 0;
        }

        visited[i][j] = true;

        return 1 + dfs(grid, i-1, j, visited) + dfs(grid, i+1, j, visited) + dfs(grid, i, j - 1, visited) + dfs(grid, i, j + 1, visited);
    }
}
