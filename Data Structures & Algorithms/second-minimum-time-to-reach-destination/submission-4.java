class Solution {
    public int secondMinimum(int n, int[][] edges, int time, int change) {

        List<Integer>[] graph = new List[n+1];
        
        for(int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for(int[] edge : edges) {
            int node1 = edge[0];
            int node2 = edge[1];
            graph[node1].add(node2);
            graph[node2].add(node1);
        }

        int[] fastest = new int[n+1];
        int[] secondFastest = new int[n+1];
        Arrays.fill(fastest, -1);
        Arrays.fill(secondFastest, -1);
        fastest[1] = 0;

        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{1,0});
        while(!queue.isEmpty()) {
            int[] node = queue.poll();
            int nodeId = node[0];
            int distance = node[1];
            for(int neighbor : graph[nodeId]) {
                int nextDistance = distance + 1;
                if(fastest[neighbor] == -1) {
                    fastest[neighbor] = nextDistance;
                    queue.add(new int[]{neighbor, nextDistance});
                } else if (nextDistance > fastest[neighbor] && secondFastest[neighbor] == -1) {
                    secondFastest[neighbor] = nextDistance;
                    queue.add(new int[]{neighbor, nextDistance});
                }
            }
        }

        int result = 0;
        for(int i = 1; i <= secondFastest[n]; i++) {
            if((result / change) % 2 == 1) {
                result = ((result / change) + 1) * change;
            }
            result += time;
        }

        return result;
    }
}
