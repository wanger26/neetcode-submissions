class Solution {
    public int minCostConnectPoints(int[][] points) {
        // Time: O(n^2*logn)
        // Space: O(n^2)

        int n = points.length;
        Set<Integer> visited = new HashSet<>();
        PriorityQueue<int[]> minQueue = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        minQueue.add(new int[] {0, 0});

        int result = 0;
        while (visited.size() < n) {
            int[] node = minQueue.poll();

            int index = node[0];
            if(visited.contains(index)) {
                continue;
            }

            visited.add(index);

            int[] point = points[index];
            result += node[1];

            for(int i = 0; i < n; i++) {
                if(visited.contains(i)) {
                    continue;
                }

                int distance = Math.abs(point[0] - points[i][0]) + Math.abs(point[1] - points[i][1]);
                minQueue.add(new int[] {i, distance});
            }
        }

        return result;
    }
}
