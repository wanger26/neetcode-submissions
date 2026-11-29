class Solution {
    public boolean validTree(int n, int[][] edges) {

        // Time: O(v+e)
        // Space: O(v)
        if (edges.length != n - 1) {
            return false;
        }

        UnionFind uf = new UnionFind(n);
        for (int[] edge : edges) {
            int node1 = edge[0];
            int node2 = edge[1];

            if(!uf.union(node1, node2)) {
                return false;
            }
        }


        return true;
    }

    class UnionFind {
        private final int[] parent;
        private final int[] rank;

        UnionFind(int n) {
            this.parent = new int[n];
            this.rank = new int[n];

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
