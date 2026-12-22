class Solution {
    public int secondMinimum(int n, int[][] edges, int time, int change) {
        List<Integer>[] graph = new List[n + 1];
        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            int a = edge[0];
            int b = edge[1];

            graph[a].add(b);
            graph[b].add(a);
        }

        int[] fastest = new int[n + 1];
        int[] secondFastest = new int[n + 1];
        Arrays.fill(fastest, -1);
        Arrays.fill(secondFastest, -1);
        fastest[1] = 0;

        Queue<Integer> queue = new LinkedList<>();
        queue.add(1);

        int distance = 0;
        while (!queue.isEmpty()) {
            distance++;
            int initalSize = queue.size();
            for (int i = 0; i < initalSize; i++) {
                int node = queue.poll();
                for (int neighbor : graph[node]) {
                    if (fastest[neighbor] == -1) {
                        fastest[neighbor] = distance;
                        queue.add(neighbor);
                    } else if (distance > fastest[neighbor] && secondFastest[neighbor] == -1) {
                        secondFastest[neighbor] = distance;
                        queue.add(neighbor);
                    }
                }
            }
        }

        int result = 0;
        for (int i = 1; i <= secondFastest[n]; i++) {
            if ((result / change) % 2 == 1) {
                result = ((result / change) + 1) * change;
            }
            result += time;
        }

        return result;
    }
}
