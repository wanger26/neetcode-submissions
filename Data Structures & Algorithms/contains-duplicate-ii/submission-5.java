class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> window = new HashSet<>();
        int left = 0;
        for(int right = 0; right < nums.length; right++) {
            if(right - left > k) {
                window.remove(nums[left++]);
            }

            if(!window.add(nums[right])) {
                return true;
            }
        }

        return false;
    }
}