class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        // gas: [1,2,3,4]
        // cost: [2,2,4,1]
        //       -1,0,-1,3
        //       -1,-1,-2,1


        int result = 0;
        int differenceOnRoute = 0;
        int totalDifference = 0;

        for(int i = 0; i < gas.length; i++) {
            int difference = gas[i] - cost[i];
            totalDifference += difference;

            if(difference < 0 && totalDifference < 0) {
                result = -1;
            } else if (result == -1 && difference > 0) {
                result = i;
            }
        }

        return totalDifference < 0 ? -1 : result;
    }
}
