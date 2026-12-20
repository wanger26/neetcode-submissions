class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);
        return dp(nums, -1, 0, new ArrayList<>());
    }

    private List<Integer> dp(int[] nums, int prevIndex, int index, List<Integer> current) {
        if(index == nums.length) {
            return new ArrayList<>(current);
        }

        List<Integer> result = new ArrayList<>();
        // Option 1: Add to current subset
        if(prevIndex == -1 || nums[index] % nums[prevIndex] == 0) {
            current.add(nums[index]);
            result = dp(nums, index, index + 1, current);
            current.removeLast();
        }

        // Option 2: Do not add to current subset
        List<Integer> skipResult = dp(nums, prevIndex, index + 1, current);
        if(result.size() < skipResult.size()) {
            result = skipResult;
        }

        return result;
    }
}