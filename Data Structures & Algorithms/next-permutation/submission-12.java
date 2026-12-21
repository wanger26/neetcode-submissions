class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;

        int index = n - 2;
        while (index >= 0 && nums[index] >= nums[index + 1]) {
            index--;
        }

        // Swap smallest greater than current value from decreasing block
        if (index >= 0) {
            int swapIndex = index + 1;
            // Swap with smallest element bigger than current val
            for(int i = index + 1; i < n; i++) {
                if(nums[index] < nums[i] && nums[i] <= nums[swapIndex]) {
                    swapIndex = i;
                }
            }

            int temp = nums[index];
            nums[index] = nums[swapIndex];
            nums[swapIndex] = temp;
        }

        // Sort remaning part of array by flipping it
        int left = index + 1;
        int right = n - 1;
        while(left <= right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }
}