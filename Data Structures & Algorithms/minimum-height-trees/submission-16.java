class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {

        if(n == 1) {
            return List.of(0);
        }

        List<Integer>[] graph = new List[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        int[] indegree = new int[n];

        for (int[] edge : edges) {
            int nodeA = edge[0];
            int nodeB = edge[1];

            graph[nodeA].add(nodeB);
            graph[nodeB].add(nodeA);

            indegree[nodeA]++;
            indegree[nodeB]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for(int i = 0; i < n; i++) {
            if(indegree[i] == 1) {
                queue.add(i);
            }
        }

        int remaining = n;
        while(remaining > 2) {
            int initalSize = queue.size();
            remaining -= initalSize;
            for(int i = 0; i < initalSize; i++) {
                int node = queue.poll();
                for(int parent : graph[node]) {
                    indegree[parent]--;
                    if(indegree[parent] == 1) {
                        queue.add(parent);
                    }
                }
            }
        }

        return new ArrayList<>(queue);
    }
}