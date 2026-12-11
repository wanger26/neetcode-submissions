class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;

        // Finding first slot in nums to swap with - first slot that is not non decreasing left to
        // right
        int index = n - 2;
        while (index >= 0 && nums[index] >= nums[index + 1]) {
            index--;
        }
        int swapIndex = index;

        if (swapIndex >= 0) {
            // Find next biggest
            index = n - 1;
            while (nums[index] <= nums[swapIndex]) {
                index--;
            }
            swap(nums, swapIndex, index);
        }

        int left = swapIndex + 1;
        int right = n - 1;
        // Reverse after index
        while (left < right) {
            swap(nums, left, right);
            left++;
            right--;
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}