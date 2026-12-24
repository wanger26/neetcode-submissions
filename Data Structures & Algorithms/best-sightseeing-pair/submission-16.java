class Solution {
    public int maxScoreSightseeingPair(int[] values) {
        
        int result = Integer.MIN_VALUE;

        int left = 0;
        for(int right = 1; right < values.length; right++) {
            result = Math.max(result, values[right] + values[left] - (right - left));
            if(values[left] <= values[right]) {
                left = right;
            }    
        }

        return result;
    }
}
