class Solution {
    public int maxWidthRamp(int[] nums) {
        int n = nums.length;

        int[] maxToRight = nums.clone();
        for(int i = n-2; i >= 0; i--) {
            maxToRight[i] = Math.max(nums[i], maxToRight[i+1]);
        }

        int left = 0;
        int result = 0;
        for(int right = 0; right < n; right++) {
            while(nums[left] > maxToRight[right]) {
                left++;
            }
            result = Math.max(result, right - left);
        }

        return result;

    }
}
