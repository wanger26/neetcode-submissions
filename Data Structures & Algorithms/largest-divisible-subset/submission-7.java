class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);

        List<Integer>[][] memo = new List[nums.length+1][nums.length];
        return dp(nums, -1, 0, new ArrayList<>(), memo);
    }

    private List<Integer> dp(int[] nums, int prevIndex, int index, List<Integer> current, List<Integer>[][] memo) {
        if(index == nums.length) {
            return new ArrayList<>(current);
        } else if (memo[prevIndex+1][index] != null) {
            return memo[prevIndex+1][index];
        }

        List<Integer> result = new ArrayList<>();
        // Option 1: Add to current subset
        if(prevIndex == -1 || nums[index] % nums[prevIndex] == 0) {
            current.add(nums[index]);
            result = dp(nums, index, index + 1, current, memo);
            current.removeLast();
        }

        // Option 2: Do not add to current subset
        List<Integer> skipResult = dp(nums, prevIndex, index + 1, current, memo);
        if(result.size() < skipResult.size()) {
            result = skipResult;
        }

        memo[prevIndex+1][index] = result;
        return result;
    }
}