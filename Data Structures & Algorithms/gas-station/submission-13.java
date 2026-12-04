class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int result = 0;
        int differenceOnRoute = 0;
        int totalDifference = 0;

        for (int i = 0; i < gas.length; i++) {
            int difference = gas[i] - cost[i];
            totalDifference += difference;
            differenceOnRoute += difference;

            if (differenceOnRoute < 0) {
                result = i + 1;
                differenceOnRoute = 0;
            }
        }

        return totalDifference < 0 ? -1 : result;
    }
}