class Solution {
    public long minimumFuelCost(int[][] roads, int seats) {
        int n = roads.length + 1;
        List<List<Integer>> graph = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] road : roads) {
            graph.get(road[0]).add(road[1]);
            graph.get(road[1]).add(road[0]);
        }

        int[] parent = new int[n];
        int[] order = new int[n];
        parent[0] = -1;
        order[0] = 0;
        int size = 1;

        for (int i = 0; i < size; i++) {
            int city = order[i];
            for (int neighbor : graph.get(city)) {
                if (neighbor == parent[city]) {
                    continue;
                }
                parent[neighbor] = city;
                order[size++] = neighbor;
            }
        }

        long[] people = new long[n];
        Arrays.fill(people, 1L);

        long fuel = 0;
        for (int i = size - 1; i > 0; i--) {
            int city = order[i];
            fuel += (people[city] + seats - 1) / seats;
            people[parent[city]] += people[city];
        }
        return fuel;
    }
}