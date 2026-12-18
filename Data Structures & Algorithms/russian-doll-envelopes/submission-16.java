class Solution {
    public int maxEnvelopes(int[][] envelopes) {

        // Time: O(n^2)
        // Space: O(n)

        int n = envelopes.length;

        Arrays.sort(envelopes, (a,b) -> {
            int result = a[0] - b[0];
            if(result == 0) {
                return a[1] - b[1];
            }
            return result;
        });

        int result = 1;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);

        for (int i = n-1; i >= 0; i--) {
            for(int j = i + 1; j < n; j++) {
                if(envelopes[i][0] < envelopes[j][0] && envelopes[i][1] < envelopes[j][1]) {
                    dp[i] = Math.max(dp[i], 1 + dp[j]);
                    result = Math.max(result, dp[i]);
                }
            }
        }

        return result;
    }
}