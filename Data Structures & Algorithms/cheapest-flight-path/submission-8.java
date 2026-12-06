class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        // Time: O(k*(v+e))
        // Space: O(v+e)
        List<int[]>[] graph = new List[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] flight : flights) {
            int from = flight[0];
            int to = flight[1];
            int price = flight[2];

            graph[from].add(new int[] {to, price});
        }

        int[] minCost = new int[n];
        Arrays.fill(minCost, Integer.MAX_VALUE);
        minCost[src] = 0;

        for (int i = 0; i < k + 1; i++) {
            int[] nextMinCost = minCost.clone();
            for (int from = 0; from < n; from++) {
                int currentCost = minCost[from];

                if (currentCost == Integer.MAX_VALUE) {
                    continue;
                }

                for (int[] neighbor : graph[from]) {
                    int to = neighbor[0];
                    int cost = neighbor[1];

                    if (currentCost + cost < nextMinCost[to]) {
                        nextMinCost[to] = currentCost + cost;
                    }
                }
            }
            minCost = nextMinCost;
        }

        return minCost[dst] == Integer.MAX_VALUE ? -1 : minCost[dst];
    }
}
