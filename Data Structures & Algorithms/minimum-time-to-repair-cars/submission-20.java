class Solution {
    public long repairCars(int[] ranks, int cars) {
        long left = 1;
        long right = ranks[0] * (long)cars * (long)cars;

        long result = 0;
        while(left <= right) {
            long pivot = (left + right) / 2;

            int carsRepaired = 0;
            for(int rank : ranks) {
                carsRepaired += Math.sqrt(pivot/rank);
            }

            if(carsRepaired >= cars) {
                result = pivot;
                right = pivot - 1;
            } else {
                left = pivot + 1;
            }
        }

        return result;
    }
}
