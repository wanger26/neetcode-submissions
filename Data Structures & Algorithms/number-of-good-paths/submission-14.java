class Solution {
    public int numberOfGoodPaths(int[] vals, int[][] edges) {
        int n = vals.length;
        List<Integer>[] graph = new List[n];
        Map<Integer, List<Integer>> nodesByValue = new TreeMap<>();
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();

            if (!nodesByValue.containsKey(vals[i])) {
                nodesByValue.put(vals[i], new ArrayList<>());
            }
            nodesByValue.get(vals[i]).add(i);
        }

        for (int[] edge : edges) {
            int a = edge[0];
            int b = edge[1];

            graph[a].add(b);
            graph[b].add(a);
        }

        int result = 0;
        UnionFind uf = new UnionFind(n);
        for (List<Integer> nodesForGivenValue : nodesByValue.values()) {
            for (int node : nodesForGivenValue) {
                for (int neighbor : graph[node]) {
                    if (vals[neighbor] <= vals[node]) {
                        uf.union(node, neighbor);
                    }
                }
            }

            Map<Integer, Integer> countByRoot = new HashMap<>();
            for (int node : nodesForGivenValue) {
                int root = uf.find(node);
                countByRoot.put(root, countByRoot.getOrDefault(root, 0) + 1);
            }

            for (int count : countByRoot.values()) {
                result += (count * (count + 1)) / 2;
            }
        }
        return result;
    }

    class UnionFind {
        private int[] parent;
        private int[] rank;

        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
                rank[i] = 1;
            }
        }

        int find(int value) {
            if (value != parent[value]) {
                parent[value] = find(parent[value]);
            }
            return parent[value];
        }

        void union(int value1, int value2) {
            int parent1 = find(value1);
            int parent2 = find(value2);

            if (parent1 == parent2) {
                return;
            } else if (rank[parent1] < rank[parent2]) {
                parent[parent1] = parent2;
                rank[parent2] += rank[parent1];
            } else {
                parent[parent2] = parent1;
                rank[parent1] += rank[parent2];
            }
        }
    }
}
