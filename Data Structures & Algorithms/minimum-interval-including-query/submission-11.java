class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals, (a,b) -> a[0] - b[0]);
        TreeMap<Integer, List<Integer>> valueToIndex = new TreeMap<>();
        for(int i = 0; i < queries.length; i++) {
            int value = queries[i];
            if(!valueToIndex.containsKey(value)) {
                valueToIndex.put(value, new ArrayList<>());
            }
            valueToIndex.get(value).add(i);
        }

        Arrays.sort(queries);

        PriorityQueue<Integer> minHeap = new PriorityQueue<>((a,b) -> {
            int aSize = intervals[a][1] - intervals[a][0];
            int bSize = intervals[b][1] - intervals[b][0];

            return aSize - bSize;
        });

        int intervalIndex = 0;
        int[] result = new int[queries.length];
        for(Map.Entry<Integer, List<Integer>> entry : valueToIndex.entrySet()) {
            int query = entry.getKey();

            while(intervalIndex < intervals.length && query >= intervals[intervalIndex][0]) {
                minHeap.add(intervalIndex++);
            }

            while(!minHeap.isEmpty() && intervals[minHeap.peek()][1] < query) {
                minHeap.poll();
            }

            int value = minHeap.isEmpty() ? -1 : intervals[minHeap.peek()][1] - intervals[minHeap.peek()][0] + 1;
            for(int index : entry.getValue()) {
                result[index] = value;
            }
        }

        return result;
    }
}
