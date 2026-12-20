class Solution {
    public int maxWidthRamp(int[] nums) {
        int n = nums.length;

        int[] maxToRight = new int[n];
        maxToRight[n-1] = nums[n-1];
        for(int i = n - 2; i >= 0; i--) {
            maxToRight[i] = Math.max(nums[i], maxToRight[i+1]);
        }

        int result = 0;
        int left = 0;

        for(int right = 0; right < n; right++) {
            while(nums[left] > maxToRight[right]) {
                left++;
            }

            result = Math.max(result, right - left);
        }

        return result;
    }
}
