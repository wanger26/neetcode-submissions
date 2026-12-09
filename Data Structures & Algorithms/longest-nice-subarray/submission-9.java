class Solution {
    public int longestNiceSubarray(int[] nums) {
        int result = 0;
        int left = 0;
        int currentValue = 0;
        for (int right = 0; right < nums.length; right++) {
            while (left <= right && (currentValue & nums[right]) != 0) {
                currentValue ^= nums[left];
                left++;
            }
            currentValue |= nums[right];
            result = Math.max(result, right - left + 1);
        }

        return result;
    }
}
