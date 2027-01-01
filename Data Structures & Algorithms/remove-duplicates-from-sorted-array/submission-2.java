class Solution {
    public int removeDuplicates(int[] nums) {

        // 1,2,3,3,4,4
        //       | |
        int replaceIndex = 0;
        for(int i = 1; i < nums.length; i++) {
            if(nums[replaceIndex] == nums[i]) {
                continue;
            }
            replaceIndex++;
            nums[replaceIndex] = nums[i];
        }

        return replaceIndex + 1;
    }
}