class Solution {
    public int maxScoreSightseeingPair(int[] values) {
        int biggestIndex = 0;

        int result = 0;
        for(int i = 1; i < values.length; i++) {
            result = Math.max(result, values[biggestIndex] + values[i] - (i - biggestIndex));
            if(values[i] + i >= values[biggestIndex] + biggestIndex) {
                biggestIndex = i;
            }
        }

        return result;
    }
}
