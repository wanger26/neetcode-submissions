class Solution {

    private static final int[][] DIRECTIONS = new int[][]{{0, 1}, {0, -1}, {1,0}, {-1,0}};

    public int minCost(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[][] minCost = new int[n][m];
        for(int i = 0; i < n; i++) {
            Arrays.fill(minCost[i], Integer.MAX_VALUE);
        }
        minCost[0][0] = 0;

        PriorityQueue<int[]> queue = new PriorityQueue<>((a,b) -> a[2] - b[2]);
        queue.add(new int[]{0,0,0});

        while(!queue.isEmpty()) {
            int[] node = queue.poll();
            int i = node[0];
            int j = node[1];
            int distance = node[2];

            for(int directionIndex = 0; directionIndex < 4; directionIndex++) {
                int[] direction = DIRECTIONS[directionIndex];
                int nextI = node[0] + direction[0];
                int nextJ = node[1] + direction[1];
                if(nextI < 0 || nextJ < 0 || nextI == n || nextJ == m) {
                    continue;
                }

                int nextDistance = directionIndex + 1 == grid[i][j] ? distance : distance + 1;
                if(nextDistance < minCost[nextI][nextJ]) {
                    minCost[nextI][nextJ] = nextDistance;
                    queue.add(new int[]{nextI, nextJ, nextDistance});
                }
            }
        }

        return minCost[n-1][m-1];
    }
}
