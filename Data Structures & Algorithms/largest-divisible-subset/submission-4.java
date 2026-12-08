class Solution {
    private List<Integer> result;

    public List<Integer> largestDivisibleSubset(int[] nums) {
        result = new ArrayList<>();
        Arrays.sort(nums);
        dp(nums, -1, 0, new ArrayList<>());
        return result;
    }

    private void dp(int[] nums, int prevIndex, int index, List<Integer> current) {
        if (index == nums.length) {
            if (result.size() < current.size()) {
                result = new ArrayList<>(current);
            }
            return;
        }

        // Option 1: Add current index if possible
        if(prevIndex == -1 || nums[index] % nums[prevIndex] == 0) {
            current.add(nums[index]);
            dp(nums, index, index + 1, current);
            current.removeLast();
        }

        // Option 2: Skip current index
        dp(nums, prevIndex, index + 1, current);
    }
}