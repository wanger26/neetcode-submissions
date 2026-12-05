class Solution {
    //    
    // [5,1,3]

    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while(left <= right) {
            int pivot = (left + right)/2;

            if(nums[pivot] == target) {
                return pivot;
            } else if (nums[left] <= nums[pivot]) {
                if(target >= nums[left] && target < nums[pivot]) {
                    right = pivot - 1;
                } else {
                    left = pivot + 1;
                }
            } else {
                if(nums[pivot] < target && target <= nums[right]) {
                    left = pivot + 1;
                } else {
                    right = pivot - 1;
                }
            }
        }

        return -1;
    }
}
