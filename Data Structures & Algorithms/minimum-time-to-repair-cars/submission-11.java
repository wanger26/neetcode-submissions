class Solution {
    public long repairCars(int[] ranks, int cars) {

        // Let U be min rank * cars^2
        // Time: O(rlogU)
        // Space: O(1)
        long lowestRank = Integer.MAX_VALUE;
        for (int rank : ranks) {
            lowestRank = Math.min(lowestRank, rank);
        }

        long left = 1;
        long right = (long) cars * (long) cars * lowestRank;

        long result = 0;
        while (left <= right) {
            long allowedTime = (left + right) / 2L;

            long totalCarsCompleted = 0L;
            for (int rank : ranks) {
                totalCarsCompleted += Math.sqrt((double) allowedTime / (double) rank);

                if (totalCarsCompleted >= cars) {
                    break;
                }
            }

            if (cars <= totalCarsCompleted) {
                result = allowedTime;
                right = allowedTime - 1;
            } else {
                left = allowedTime + 1;
            }
        }

        return result;
    }
}
