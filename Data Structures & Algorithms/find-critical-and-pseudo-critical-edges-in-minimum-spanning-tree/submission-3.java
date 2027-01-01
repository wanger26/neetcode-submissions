class Solution {
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        Integer[] edgeIndex = new Integer[edges.length];
        for (int i = 0; i < edges.length; i++) {
            edgeIndex[i] = i;
        }
        Arrays.sort(edgeIndex, (a, b) -> edges[a][2] - edges[b][2]);

        List<List<Integer>> result = List.of(new ArrayList<>(), new ArrayList<>());
        int mstOfGraph = mst(n, edges, edgeIndex, -1, -1);
        if (mstOfGraph == Integer.MAX_VALUE) {
            return result;
        }

        for (int index = 0; index < edges.length; index++) {
            if (mst(n, edges, edgeIndex, index, -1) > mstOfGraph) {
                result.get(0).add(index);
            } else if (mst(n, edges, edgeIndex, -1, index) == mstOfGraph) {
                result.get(1).add(index);
            }
        }

        return result;
    }

    private int mst(int n, int[][] edges, Integer[] indexToEdgesSorted, int skip, int force) {
        UnionFind uf = new UnionFind(n);
        int weight = 0;
        int count = 0;

        if (force != -1) {
            int[] edge = edges[force];
            uf.union(edge[0], edge[1]);
            weight += edge[2];
            count++;
        }

        for (int index : indexToEdgesSorted) {
            if (index == skip || index == force) {
                continue;
            }

            int[] edge = edges[index];
            if (uf.union(edge[0], edge[1])) {
                count++;
                weight += edge[2];
            }

            if (count == n - 1) {
                return weight;
            }
        }

        return count == n - 1 ? weight : Integer.MAX_VALUE;
    }

    class UnionFind {
        int[] parent;
        int[] rank;

        UnionFind(int n) {
            this.parent = new int[n];
            this.rank = new int[n];

            Arrays.fill(rank, 1);

            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int node) {
            if (parent[node] != node) {
                parent[node] = find(parent[node]);
            }
            return parent[node];
        }

        boolean union(int node1, int node2) {
            int parent1 = find(node1);
            int parent2 = find(node2);

            if (parent1 == parent2) {
                return false;
            } else if (rank[parent1] < rank[parent2]) {
                parent[parent1] = parent2;
                rank[parent2] += rank[parent1];
            } else {
                parent[parent2] = parent1;
                rank[parent1] += rank[parent2];
            }

            return true;
        }
    }
}