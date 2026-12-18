class SummaryRanges {

    private UnionFind uf;

    public SummaryRanges() {
        uf = new UnionFind();
    }

    public void addNum(int value) {
        uf.add(value);
        uf.union(value, value - 1);
        uf.union(value, value + 1);
    }

    public int[][] getIntervals() {
        return uf.getIntervals();
    }

    class UnionFind {
        private Map<Integer, Integer> parent;
        private Map<Integer, Integer> rank;

        UnionFind() {
            parent = new HashMap<>();
            rank = new HashMap<>();
        }

        void add(int node) {
            if (!parent.containsKey(node)) {
                parent.put(node, node);
                rank.put(node, 1);
            }
        }

        int find(int node) {
            if (parent.get(node) != node) {
                parent.put(node, find(parent.get(node)));
            }

            return parent.get(node);
        }

        void union(int node1, int node2) {
            if (!parent.containsKey(node1) || !parent.containsKey(node2)) {
                return;
            }

            int parent1 = find(node1);
            int parent2 = find(node2);

            if (parent1 == parent2) {
                return;
            } else if (rank.get(parent1) < rank.get(parent2)) {
                parent.put(parent1, parent2);
                rank.put(parent2, rank.get(parent2) + rank.get(parent1));
            } else {
                parent.put(parent2, parent1);
                rank.put(parent1, rank.get(parent1) + rank.get(parent2));
            }
        }

        int[][] getIntervals() {
            Map<Integer, int[]> intervals = new HashMap<>();
            for(Map.Entry<Integer, Integer> entry : parent.entrySet()) {
                int value = entry.getKey();
                int entryParent = find(entry.getValue());
                
                if(!intervals.containsKey(entryParent)) {
                    intervals.put(entryParent, new int[]{value, value});
                } else {
                    int[] interval = intervals.get(entryParent);
                    interval[0] = Math.min(interval[0], value);
                    interval[1] = Math.max(interval[1], value);
                }
            }

            int index = 0;
            int[][] result = new int[intervals.size()][2];
            for(int[] interval : intervals.values()) {
                result[index++] = interval;
            }
            Arrays.sort(result, (a,b) -> a[0] - b[0]);

            return result;
        }
    }
}
