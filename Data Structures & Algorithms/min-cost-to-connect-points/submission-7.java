class Solution {
    public int minCostConnectPoints(int[][] points) {

        // Time: O(n^2)
        // Space: O(n)
        int n = points.length;

        int[] cost = new int[n];
        Arrays.fill(cost, Integer.MAX_VALUE);
        boolean[] visited = new boolean[n];

        int node = 0;
        int result = 0;
        for(int edge = 0; edge < n - 1; edge++) {
            visited[node] = true;
            int minCost = Integer.MAX_VALUE;
            int minCostIndex = -1;

            for(int neighbor = 0; neighbor < n; neighbor++) {
                if(visited[neighbor]) {
                    continue;
                }

                int costToNeighbor = Math.abs(points[node][0] - points[neighbor][0]) + Math.abs(points[node][1] - points[neighbor][1]);
                cost[neighbor] = Math.min(cost[neighbor], costToNeighbor);

                if(cost[neighbor] < minCost) {
                    minCost = cost[neighbor];
                    minCostIndex = neighbor;
                }
            }

            result += minCost;
            node = minCostIndex;
        }

        return result;
    }
}
