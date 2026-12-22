class Solution {
    public int largestPathValue(String colors, int[][] edges) {
        int n = colors.length();
        List<Integer>[] graph = new List[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        int[] indegree = new int[n];
        for (int[] edge : edges) {
            graph[edge[0]].add(edge[1]);
            indegree[edge[1]]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        int processed = 0;
        int result = 0;
        int[][] dp = new int[n][26];

        while (!queue.isEmpty()) {
            processed++;

            int node = queue.poll();
            int color = colors.charAt(node) - 'a';

            dp[node][color]++;
            result = Math.max(result, dp[node][color]);

            for (int neighbor : graph[node]) {
                for (int c = 0; c < 26; c++) {
                    dp[neighbor][c] = Math.max(
                        dp[neighbor][c], dp[node][c]
                    );
                }

                indegree[neighbor]--;
                if (indegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        return processed == n ? result : -1;
    }
}