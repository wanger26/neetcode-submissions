class Solution {
    private static final int[][] DIRECTIONS = new int[][] {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    public int trapRainWater(int[][] heightMap) {

        // Time: O((m*n*log(n*m))
        // Space: O(m*n)
        int n = heightMap.length;
        int m = heightMap[0].length;

        boolean[][] visited = new boolean[n][m];
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[2] - b[2]);

        for (int i = 0; i < n; i++) {
            minHeap.add(new int[] {i, 0, heightMap[i][0]});
            minHeap.add(new int[] {i, m - 1, heightMap[i][m - 1]});

            visited[i][0] = true;
            visited[i][m - 1] = true;
        }

        for (int j = 0; j < m; j++) {
            minHeap.add(new int[] {0, j, heightMap[0][j]});
            minHeap.add(new int[] {n - 1, j, heightMap[n - 1][j]});

            visited[0][j] = true;
            visited[n - 1][j] = true;
        }

        int result = 0;
        while (!minHeap.isEmpty()) {
            int[] node = minHeap.poll();
            int i = node[0];
            int j = node[1];
            int height = node[2];

            for (int[] direction : DIRECTIONS) {
                int nextI = i + direction[0];
                int nextJ = j + direction[1];

                if (nextI < 0 || nextJ < 0 || nextI == n || nextJ == m || visited[nextI][nextJ]) {
                    continue;
                }

                visited[nextI][nextJ] = true;
                int nextHeight = heightMap[nextI][nextJ];

                result += Math.max(0, height - nextHeight);
                minHeap.add(new int[] {nextI, nextJ, Math.max(height, nextHeight)});
            }
        }

        return result;
    }
}
