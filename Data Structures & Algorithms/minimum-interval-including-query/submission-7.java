class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {

        // [[1,3],[2,3],[3,7],[6,6]]
        //                |
        int n = intervals.length;
        int q = queries.length;

        Arrays.sort(intervals, (a,b) -> a[0] - b[0]);

        Map<Integer, Stack<Integer>> queryToIndex = new HashMap<>();
        for(int i = 0; i < q; i++) {
            int query = queries[i];
            if(!queryToIndex.containsKey(query)) {
                queryToIndex.put(query, new Stack<>());
            }
            queryToIndex.get(query).push(i);
        }

        Arrays.sort(queries);

        PriorityQueue<int[]> minQueue = new PriorityQueue<>((a,b) -> {
            int aSize = a[1] - a[0] + 1;
            int bSize = b[1] - b[0] + 1;

            return aSize - bSize;
        });

        int intervalIndex = 0;
        int[] result = new int[q];
        for(int query : queries) {

            while(!minQueue.isEmpty() && minQueue.peek()[1] < query) {
                minQueue.poll();
            }

            while(intervalIndex < n && intervals[intervalIndex][0] <= query) {
                if(query <= intervals[intervalIndex][1]) {
                    minQueue.add(intervals[intervalIndex]);
                }
                intervalIndex++;
            }

            int queryIndex = queryToIndex.get(query).pop();
            if(minQueue.isEmpty()) {
                result[queryIndex] = -1;
            } else {
                int[] interval = minQueue.peek();
                result[queryIndex] = interval[1] - interval[0] + 1;
            }
        }

        return result;
    }
}
