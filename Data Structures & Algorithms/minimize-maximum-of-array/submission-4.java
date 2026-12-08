class Solution {
    public int minimizeArrayValue(int[] nums) {
        int currentSum = 0;

        int result = 0;
        for(int i = 0; i < nums.length; i++) {
            currentSum += nums[i];
            int minNum = (currentSum + i) / (i+1);
            result = Math.max(result, minNum);
        }

        return result;
    }
}
