class Solution {
    public int minCostConnectPoints(int[][] points) {

        // Time: O(n^2logn)
        // Space: O(n^2)

        int n = points.length;
        boolean[] visited = new boolean[n];
        int[] minCost = new int[n];
        Arrays.fill(minCost, Integer.MAX_VALUE);

        PriorityQueue<int[]> minQueue = new PriorityQueue<>((a,b) -> a[2] - b[2]);
        minQueue.add(new int[]{0, 0, 0});

        int added = 0;
        while(added < n) {
            int[] edge = minQueue.poll();
            int from = edge[0];
            int to = edge[1];
            int weight = edge[2];

            if(visited[to]) {
                continue;
            }

            visited[to] = true;
            added++;
            minCost[to] = Math.min(minCost[to], weight);

            int[] point = points[to];
            for(int neighbor = 0; neighbor < n; neighbor++) {
                if(visited[neighbor]) {
                    continue;
                }

                int neighborWeight = Math.abs(point[0] - points[neighbor][0]) + Math.abs(point[1] - points[neighbor][1]);
                minQueue.add(new int[]{to, neighbor, neighborWeight});
            }
        }

        int result = 0;
        for(int i = 0; i < n; i++) {
            result += minCost[i];
        }
        
        return result;
    }
}
