class Solution {

    private static final int[][] DIRECTIONS = new int[][]{{0, 1}, {0,-1}, {1,0}, {-1,0}};

    public int minCost(int[][] grid) {

        // Time: O((n*m)log(n*m))
        // Space: O(n*m)
        int n = grid.length;
        int m = grid[0].length;

        List<int[]>[] graph = new List[n*m];
        for(int i = 0; i < n*m; i++) {
            graph[i] = new LinkedList<>();
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                int index = i * m + j;
                
                int direction = grid[i][j];
                if(direction == 1 && j + 1 < m) {
                    graph[index].add(new int[]{index+1, 0});
                } else if (direction == 2 && j - 1 >= 0) {
                    graph[index].add(new int[]{index-1, 0});
                } else if (direction == 3 && i + 1 < n) {
                    graph[index].add(new int[]{index+m, 0});
                } else if (direction == 4 && i - 1 >= 0) {
                    graph[index].add(new int[]{index-m, 0});
                }

                for(int k = 0; k < DIRECTIONS.length; k++) {
                    int[] otherMove = DIRECTIONS[k];

                    int nextRow = i + otherMove[0];
                    int nextCol = j + otherMove[1];
                    if(direction == k + 1 || nextRow < 0 || nextRow == n || nextCol < 0 || nextCol == m) {
                        continue;
                    }
                    graph[index].add(new int[]{nextRow * m + nextCol, 1});
                }
            }
        }

        boolean[] visited = new boolean[n*m];
        int[] minValues = new int[n*m];
        Arrays.fill(minValues, Integer.MAX_VALUE);
        minValues[0] = 0;
        PriorityQueue<int[]> minQueue = new PriorityQueue<>((a,b) -> a[1] - b[1]);
        minQueue.add(new int[]{0,0});

        while(!minQueue.isEmpty()) {
            int[] node = minQueue.poll();
            int nodeId = node[0];
            int weight = node[1];

            if(visited[nodeId]) {
                continue;
            }
            visited[nodeId] = true;
            for(int[] neighbor : graph[nodeId]) {
                int neighborId = neighbor[0];
                int neighborWeight = neighbor[1];

                if(neighborWeight + weight < minValues[neighborId]) {
                    minValues[neighborId] = neighborWeight + weight;
                    minQueue.add(new int[]{neighborId, neighborWeight + weight});
                }
            }
        }

        return minValues[n*m-1];
    }
}
