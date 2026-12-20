class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);
        List<Integer>[][] memo = new List[nums.length + 1][nums.length];
        return dp(nums, -1, 0, memo);
    }

    private List<Integer> dp(int[] nums, int prevIndex, int index, List<Integer>[][] memo) {
        if (index == nums.length) {
            return new ArrayList<>();
        } else if (memo[prevIndex+1][index] != null) {
            return memo[prevIndex+1][index];
        }

        List<Integer> includeResult = new ArrayList<>();
        // Option 1: Add current index if possible
        if(prevIndex == -1 || nums[index] % nums[prevIndex] == 0) {
            includeResult.add(nums[index]);
            includeResult.addAll(dp(nums, index, index + 1, memo));
        }

        // Option 2: Skip current index
        List<Integer> excludeResult = dp(nums, prevIndex, index + 1, memo);

        memo[prevIndex+1][index] = includeResult.size() > excludeResult.size() ? includeResult : excludeResult;

        return memo[prevIndex+1][index];
    }
}