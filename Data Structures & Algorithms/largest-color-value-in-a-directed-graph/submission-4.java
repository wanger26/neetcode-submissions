class Solution {
    public int largestPathValue(String colors, int[][] edges) {
        int n = colors.length();
        List<Integer>[] graph = new List[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        int[] indegree = new int[n];
        for (int[] edge : edges) {
            int from = edge[0];
            int to = edge[1];

            if (from == to) {
                return -1;
            }

            graph[from].add(to);
            indegree[to]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        int result = 0;
        int processed = 0;
        int[][] dp = new int[n][26];
        while (!queue.isEmpty()) {
            processed++;

            int node = queue.poll();
            dp[node][colors.charAt(node) - 'a']++;
            result = Math.max(result, dp[node][colors.charAt(node) - 'a']);
            for (int neighbor : graph[node]) {
                for (int i = 0; i < 26; i++) {
                    dp[neighbor][i] = Math.max(dp[neighbor][i], dp[node][i]);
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
