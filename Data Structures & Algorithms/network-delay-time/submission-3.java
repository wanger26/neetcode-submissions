class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        // Time: O((e+v)*(logv))
        // Space: O(v+e)

        List<int[]>[] graph = new List[n+1];
        for(int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for(int[] time : times) {
            int start = time[0];
            int end = time[1];
            int cost = time[2];

            graph[start].add(new int[]{end, cost});
        }

        boolean[] visited = new boolean[n+1];
        int[] minTime = new int[n+1];
        Arrays.fill(minTime, Integer.MAX_VALUE);
        minTime[k] = 0;
        
        PriorityQueue<int[]> minQueue = new PriorityQueue<>((a,b) -> a[1] - b[1]);
        minQueue.add(new int[]{k, 0});

        int result = 0;
        int visitCount = 0;
        while(!minQueue.isEmpty()) {
            int[] nodeAndWeight = minQueue.poll();
            int node = nodeAndWeight[0];
            int weight = nodeAndWeight[1];

            if(visited[node]) {
                continue;
            }

            visitCount++;
            result = weight;

            visited[node] = true;
            for(int[] edge : graph[node]) {
                int neighbor = edge[0];
                int neighborWeight = edge[1];

                if(visited[neighbor]) {
                    continue;
                }

                int newWeight = weight + neighborWeight;
                if(newWeight < minTime[neighbor]) {
                    minTime[neighbor] = newWeight;
                    minQueue.add(new int[]{neighbor, newWeight});
                }
            }
        }

        return visitCount == n ? result : -1;
    }
}
