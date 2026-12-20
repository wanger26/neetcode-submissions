class Solution {
    public int maximumInvitations(int[] favorite) {
        int n = favorite.length;

        int[] indegree = new int[n];
        for (int i = 0; i < n; i++) {
            indegree[favorite[i]]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        int[] depth = new int[n];
        boolean[] visited = new boolean[n];
        while (!queue.isEmpty()) {
            int node = queue.poll();
            visited[node] = true;

            int neighbor = favorite[node];
            indegree[neighbor]--;
            if (indegree[neighbor] == 0) {
                queue.add(neighbor);
            }

            depth[neighbor] = Math.max(depth[neighbor], depth[node] + 1);
        }

        int longestCycle = 0;
        int extendedTwoNodeCycles = 0;
        for (int node = 0; node < n; node++) {
            if (visited[node]) {
                continue;
            }

            int cycleLength = 0;
            while (!visited[node]) {
                cycleLength++;
                visited[node] = true;
                node = favorite[node];
            }

            longestCycle = Math.max(longestCycle, cycleLength);
            if (cycleLength == 2) {
                extendedTwoNodeCycles += 2 + depth[node] + depth[favorite[node]];
            }
        }

        return Math.max(longestCycle, extendedTwoNodeCycles);
    }
}
