class Solution {
    public int maxUncrossedLines(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int[][] memo = new int[n][m];
        for(int i = 0; i < n; i++) {
            Arrays.fill(memo[i], -1);
        }
        return dp(nums1, nums2, 0, 0, memo);
    }

    private int dp(int[] nums1, int[] nums2, int index1, int index2, int[][] memo) {
        if(index1 == nums1.length || index2 == nums2.length) {
            return 0;
        } else if(memo[index1][index2] != -1) {
            return memo[index1][index2];
        }

        int result = 0;

        // If match take it and move on
        if(nums1[index1] == nums2[index2]) {
            result = 1 + dp(nums1, nums2, index1 + 1, index2 + 1, memo);
        } else {
            // Option 1: Try moving index1 up
            result = dp(nums1, nums2, index1 + 1, index2, memo);

            // Option 2: Try moving index2 up
            result = Math.max(result, dp(nums1, nums2, index1, index2+1, memo));
        }

        memo[index1][index2] = result;
        return result;
    }
}
