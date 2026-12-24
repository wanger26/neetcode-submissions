class Solution {

    private static final int[][] DIRECTIONS = new int[][]{
        {-1,0},
        {1,0},
        {0,-1},
        {0, 1}
    };

    public int trapRainWater(int[][] heightMap) {
        int n = heightMap.length;
        int m = heightMap[0].length;
        PriorityQueue<int[]> minHeap =
            new PriorityQueue<>((a, b) -> a[2] - b[2]);

        boolean[][] visited = new boolean[n][m];
        for (int i = 0; i < n; i++) {
            minHeap.add(new int[] {i, 0, heightMap[i][0]});
            minHeap.add(new int[] {i, m - 1, heightMap[i][m-1]});

            visited[i][0] = true;
            visited[i][m-1] = true;
        }

        for (int j = 0; j < m; j++) {
            if(!visited[0][j]) {
                minHeap.add(new int[] {0, j, heightMap[0][j]});
                visited[0][j] = true;
            }

            if(!visited[n-1][j]) {
                minHeap.add(new int[] {n-1, j, heightMap[n-1][j]});
                visited[n-1][j] = true;
            }
        }

        int result = 0;
        while(!minHeap.isEmpty()) {
            int[] node = minHeap.poll();
            int i = node[0];
            int j = node[1];
            int height = node[2];

            for(int[] direction : DIRECTIONS) {
                int newI = i + direction[0];
                int newJ = j + direction[1];

                if(newI < 0 || newJ < 0 || newI == n || newJ == m || visited[newI][newJ]) {
                    continue;
                }

                visited[newI][newJ] = true;
                result += Math.max(0, height - heightMap[newI][newJ]);
                minHeap.add(new int[]{newI, newJ, Math.max(height, heightMap[newI][newJ])});
            }
        }

        return result;
    }
}
