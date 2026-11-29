class Solution {

    private static final int[][] DIRECTIONS = new int[][] {
        {-1, 0},
        {1, 0},
        {0, -1},
        {0, 1},
    };

    public int orangesRotting(int[][] grid) {

        // Time: O(m*n)
        // Space: O(m*n)
        int n = grid.length;
        int m = grid[0].length;

        int numberOfFruits = 0;
        Queue<int[]> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 0) {
                    continue;
                } else if (grid[i][j] == 2) {
                    queue.add(new int[] {i, j});
                }
                numberOfFruits++;
            }
        }

        int time = -1;
        int numberOfFruitsRotten = 0;
        boolean[][] visited = new boolean[n][m];
        while (!queue.isEmpty()) {
            int initalSize = queue.size();
            for (int k = 0; k < initalSize; k++) {
                numberOfFruitsRotten++;

                int[] node = queue.poll();
                int i = node[0];
                int j = node[1];

                for (int[] direction : DIRECTIONS) {
                    if (isValid(grid, i + direction[0], j + direction[1], visited)) {
                        queue.add(new int[] {i + direction[0], j + direction[1]});
                        visited[i + direction[0]][j + direction[1]] = true;
                    }
                }
            }

            time++;
        }

        return numberOfFruitsRotten == numberOfFruits ? Math.max(time, 0) : -1;
    }

    private boolean isValid(int[][] grid, int i, int j, boolean[][] visited) {
        return !(i < 0 || j < 0 || i == grid.length || j == grid[0].length || grid[i][j] != 1 || visited[i][j]);
    }
}
