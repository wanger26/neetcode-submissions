class Solution {
    public int maxScoreSightseeingPair(int[] values) {
        
        int currentMax = values[0];
        int result = Integer.MIN_VALUE;

        for(int i = 1; i < values.length; i++) {
            currentMax = Math.max(currentMax - 1, values[i-1] - 1);
            result = Math.max(result, values[i] + currentMax);
        }

        return result;
    }
}
