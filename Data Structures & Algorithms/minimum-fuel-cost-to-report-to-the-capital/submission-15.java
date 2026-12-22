class Solution {
    public long minimumFuelCost(int[][] roads, int seats) {
        int n = roads.length + 1;
        List<Integer>[] graph = new List[n];
        for(int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        int[] indegree = new int[n];
        for(int[] edge : roads) {
            int a = edge[0];
            int b = edge[1];

            graph[a].add(b);
            graph[b].add(a);

            indegree[a]++;
            indegree[b]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for(int i = 1; i < n; i++) {
            if(indegree[i] == 1) {
                queue.add(i);
            }
        }

        int[] peopleAtCity = new int[n];
        Arrays.fill(peopleAtCity, 1);

        long result = 0;
        while(!queue.isEmpty()) {
            int city = queue.poll();
            int people = peopleAtCity[city];
            result += (long)(people + seats - 1) / seats;

            for(int neighbor : graph[city]) {
                if(city == neighbor) {
                    continue;
                }
                peopleAtCity[neighbor] += people;
                indegree[neighbor]--;
                if(indegree[neighbor] == 1 && neighbor != 0) {
                    queue.add(neighbor);
                }
            }
        }

        return result;
    }
}
