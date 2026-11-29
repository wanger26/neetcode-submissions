class Solution {
    public int maxProduct(int[] nums) {

        // Time: O(n)
        // Space: O(1)
        int n = nums.length;
        int prefix = 0;
        int suffix = 0;

        int result = nums[0];
        for(int i = 0; i < n; i++) {
            prefix = (prefix == 0 ? 1 : prefix) * nums[i];
            suffix = (suffix == 0 ? 1 : suffix) * nums[n-i-1];

            result = Math.max(result, Math.max(prefix, suffix));
        }

        return result;
    }
}
