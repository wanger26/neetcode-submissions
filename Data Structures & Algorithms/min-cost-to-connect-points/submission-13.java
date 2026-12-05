class Solution {
    public int minCostConnectPoints(int[][] points) {
        // Time: O(n^2logn)
        // Space: O(n^2)

        int n = points.length;
        boolean[] visited = new boolean[n];
        int[] minCost = new int[n];
        Arrays.fill(minCost, Integer.MAX_VALUE);

        int result = 0;
        int node = 0;
        for (int edge = 0; edge < n - 1; edge++) {
            int minWeight = Integer.MAX_VALUE;
            int minIndex = -1;
            visited[node] = true;
            for (int neighbor = 0; neighbor < n; neighbor++) {
                if (visited[neighbor]) {
                    continue;
                }

                int neighborWeight = Math.abs(points[node][0] - points[neighbor][0]) + Math.abs(points[node][1] - points[neighbor][1]);
                minCost[neighbor] = Math.min(minCost[neighbor], neighborWeight);
                if(minCost[neighbor] < minWeight) {
                    minWeight = minCost[neighbor];
                    minIndex = neighbor;
                }
            }
            node = minIndex;
            result += minWeight;
        }

        return result;
    }
}
