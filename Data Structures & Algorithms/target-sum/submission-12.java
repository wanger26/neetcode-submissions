class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        // Time: O(n*t)
        // Space: O(n*t)
        Map<String, Integer> memo = new HashMap<>();
        return dp(nums, 0, 0, target, memo);
    }

    private int dp(int[] nums, int index, int sum, int target, Map<String, Integer> memo) {
        String key = index + "," + sum;
        if(index == nums.length) {
            return sum == target ? 1 : 0;
        } else if (memo.containsKey(key)) {
            return memo.get(key);
        }

        // Option 1: Add
        int result = dp(nums, index + 1, sum + nums[index], target, memo);


        // Option 2: Subtract
        result += dp(nums, index + 1, sum - nums[index], target, memo);

        memo.put(key, result);
        return result;
    }
}
