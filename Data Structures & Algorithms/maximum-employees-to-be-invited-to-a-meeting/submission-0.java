class Solution {
    public int maximumInvitations(int[] favorite) {
        int n = favorite.length;
        int[] indegree = new int[n];

        for (int next : favorite) {
            indegree[next]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        int[] chainLength = new int[n];
        while (!queue.isEmpty()) {
            int initalSize = queue.size();
            for (int i = 0; i < initalSize; i++) {
                int node = queue.poll();
                int next = favorite[node];

                indegree[next]--;
                chainLength[next] = Math.max(chainLength[next], chainLength[node] + 1);

                if (indegree[favorite[node]] == 0) {
                    queue.add(next);
                }
            }
        }

        int mutualPairTotal = 0;
        int longestCycle = 0;
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0 || visited[i]) {
                continue;
            }

            int cycleLength = 0;
            int node = i;
            while (!visited[node]) {
                cycleLength++;
                visited[node] = true;
                node = favorite[node];
            }

            if (cycleLength == 2) {
                mutualPairTotal += 2 + chainLength[i] + chainLength[favorite[i]];
            } else {
                longestCycle = Math.max(longestCycle, cycleLength);
            }
        }

        return Math.max(longestCycle, mutualPairTotal);
    }
}
