class Solution {

    public int swimInWater(int[][] grid) {

        // Time: O(n*m*log(m*n))
        // Space: O(n*m)
        int[][] directions = new int[][]{{-1,0}, {1,0}, {0,-1}, {0,1}};
        int n = grid.length;
        int m = grid[0].length;

        PriorityQueue<int[]> minQueue =
            new PriorityQueue<>((a, b) -> grid[a[0]][a[1]] - grid[b[0]][b[1]]);
        boolean[][] visited = new boolean[n][m];
        visited[n - 1][m - 1] = true;
        minQueue.add(new int[]{n - 1, m - 1});

        while (!minQueue.isEmpty()) {
            int time = grid[minQueue.peek()[0]][minQueue.peek()[1]];
            while (!minQueue.isEmpty() && grid[minQueue.peek()[0]][minQueue.peek()[1]] <= time) {
                int[] node = minQueue.poll();
                int i = node[0];
                int j = node[1];

                if (i == 0 && j == 0) {
                    return time;
                }

                for (int[] direction : directions) {
                    if (isValid(i + direction[0], j + direction[1], visited)) {
                        minQueue.add(new int[] {i + direction[0], j + direction[1]});
                        visited[i + direction[0]][j + direction[1]] = true;
                    }
                }
            }
        }

        return -1;
    }

    private boolean isValid(int i, int j, boolean[][] visited) {
        return !(i < 0 || j < 0 || i == visited.length || j == visited[0].length || visited[i][j]);
    }
}
