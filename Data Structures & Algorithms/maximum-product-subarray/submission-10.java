class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int[] prefixSum = new int[n];
        int[] postfixSum = new int[n];

        prefixSum[0] = nums[0];
        postfixSum[n-1] = nums[n-1];

        for(int i = 1; i < n; i++) {
            prefixSum[i] = (prefixSum[i-1] == 0 ? 1 : prefixSum[i-1]) * nums[i];
            postfixSum[n-i-1] = (postfixSum[n-i] == 0 ? 1 : postfixSum[n-i]) * nums[n-i-1];
        }

        int result = nums[0];
        for(int i = 0; i < nums.length; i++) {
            result = Math.max(result, Math.max(prefixSum[i], postfixSum[i]));
        }

        return result;
    }
}
