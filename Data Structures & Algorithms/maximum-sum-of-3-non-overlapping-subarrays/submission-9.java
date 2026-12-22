class Solution {
    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        int n = nums.length;
        int[] prefixSum = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefixSum[i + 1] = nums[i] + prefixSum[i];
        }

        int[][] dp = new int[4][n + 1];

        for (int toChoose = 2; toChoose >= 0; toChoose--) {
            Arrays.fill(dp[toChoose], -1);
            int lastStart = n - (3 - toChoose) * k;

            for (int index = lastStart; index >= 0; index--) {
                int sum = prefixSum[index + k] - prefixSum[index];
                int take = sum + dp[toChoose + 1][index + k];
                int skip = dp[toChoose][index + 1];

                dp[toChoose][index] = Math.max(take, skip);
            }
        }

        int[] result = new int[3];
        int index = 0;
        int choosen = 0;
        while (choosen < 3) {
            int sum = prefixSum[index + k] - prefixSum[index];
            int take = sum + dp[choosen + 1][index + k];

            if (take == dp[choosen][index]) {
                result[choosen] = index;
                choosen++;
                index += k;
            } else {
                index++;
            }
        }

        return result;
    }
}
