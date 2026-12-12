class Solution {
    public long repairCars(int[] ranks, int cars) {

        // Time: O((c+r)*logr)
        // Space: O(r)
        PriorityQueue<long[]> nextAvail = new PriorityQueue<>((a,b) -> Long.compare(a[2], b[2]));
        for(int rank : ranks) {
            nextAvail.add(new long[]{rank, 1, rank});
        }

        long result = 0;
        while(cars > 0) {
            long[] mechanic = nextAvail.poll();
            result = mechanic[2];

            long rank = mechanic[0];
            long nextNumberOfCars = mechanic[1] + 1;
            long nextFinish = rank * nextNumberOfCars * nextNumberOfCars;
            nextAvail.add(new long[]{rank, nextNumberOfCars, nextFinish});
            cars--;
        }

        return result;
    }
}
