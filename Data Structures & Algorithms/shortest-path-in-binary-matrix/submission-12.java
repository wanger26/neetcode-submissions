class Solution {

    private static final int[][] DIRECTIONS = new int[][]{
        {-1, 0},
        {1, 0},
        {0, -1},
        {0, 1},
        {-1, -1},
        {-1, 1},
        {1, -1},
        {1, 1}
    };

    public int shortestPathBinaryMatrix(int[][] grid) {

        // [[0,0,0]
        // [1,1,0]
        // [1,1,0]]
        int n = grid.length;
        int m = grid[0].length;

        if(grid[0][0] != 0 || grid[n-1][m-1] != 0) {
            return -1;
        }

        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{0,0});

        boolean[][] visited = new boolean[n][m];

        int rounds = 0;
        while(!queue.isEmpty()) {
            rounds++;

            int initialSize = queue.size();
            for(int k = 0; k < initialSize; k++) {
                int[] node = queue.poll();
                
                int i = node[0];
                int j = node[1];

                if(i == n-1 && j == m-1) {
                    return rounds;
                }

                for(int[] direction : DIRECTIONS) {
                    int nextI = i + direction[0];
                    int nextJ = j + direction[1];

                    if(nextI < 0 || nextI == n || nextJ < 0 || nextJ == m || visited[nextI][nextJ] || grid[nextI][nextJ] != 0) {
                        continue;
                    }

                    visited[nextI][nextJ] = true;
                    queue.add(new int[]{nextI, nextJ});
                }
            }
        }


        return -1;
    }
}