class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals, (a,b) -> a[0] - b[0]);


        Map<Integer, List<Integer>> valueToIndex = new HashMap<>(); 
        for(int i = 0; i < queries.length; i++) {
            int query = queries[i];
            if(!valueToIndex.containsKey(query)) {
                valueToIndex.put(query, new ArrayList<>());
            }
            valueToIndex.get(query).add(i);
        }

        Arrays.sort(queries);

        PriorityQueue<int[]> minQueue = new PriorityQueue<>((a,b) -> {
            int sizeA = a[1] - a[0];
            int sizeB = b[1] - b[0];

            return sizeA - sizeB;
        });

        int[] result = new int[queries.length];

        int intervalIndex = 0;
        for(int query : queries) {

            while(!minQueue.isEmpty() && minQueue.peek()[1] < query) {
                minQueue.poll();
            }

            while(intervalIndex < intervals.length && query >= intervals[intervalIndex][0]) {
                if(query <= intervals[intervalIndex][1]) {
                    minQueue.add(intervals[intervalIndex]);
                }
                intervalIndex++;
            }

            for(int resultIndex : valueToIndex.get(query)) {
                int range = minQueue.isEmpty() ? -1 : minQueue.peek()[1] - minQueue.peek()[0] + 1;
                result[resultIndex] = range;
            }
        }

        return result;
        
    }
}
