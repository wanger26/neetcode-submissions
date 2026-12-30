class Solution {
    public int majorityElement(int[] nums) {
        int candidate = nums[0];
        int candidateFrequency = 1;
        int otherFrequency = 0;

        for(int i = 1; i < nums.length; i++) {
            if(nums[i] == candidate) {
                candidateFrequency++;
            } else {
                otherFrequency++;
            }

            if(otherFrequency > candidateFrequency) {
                candidateFrequency = 1;
                otherFrequency = 0;
                candidate = nums[i];
            }
        }

        return candidate;
    }
}