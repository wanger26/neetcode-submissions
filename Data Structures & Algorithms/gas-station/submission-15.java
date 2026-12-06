class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total = 0;
        int result = 0;
        int currentTrip = 0;

        for(int i = 0; i < gas.length; i++) {
            int difference = gas[i] - cost[i];
            total += difference;
            currentTrip += difference;

            if(currentTrip < 0) {
                currentTrip = 0;
                result = i + 1;
            }
        }

        return total < 0 ? -1 : result;
    }
}
