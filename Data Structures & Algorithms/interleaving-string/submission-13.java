class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        if (s1.length() + s2.length() != s3.length()) {
            return false;
        }

        return dp(s1, s2, s3, 0, 0, new Boolean[s1.length()+1][s2.length()+1]);
    }

    private boolean dp(String s1, String s2, String s3, int index1, int index2, Boolean[][] memo) {
        if (index1 == s1.length() && index2 == s2.length()) {
            return true;
        } else if (memo[index1][index2] != null) {
            return memo[index1][index2];
        }

        boolean result = false;

        int index3 = index1 + index2;

        // Option 1: Use S1
        if (index1 < s1.length() && s1.charAt(index1) == s3.charAt(index3)) {
            result |= dp(s1, s2, s3, index1 + 1, index2, memo);
        }

        // Option 2L Use S2
        if (!result && index2 < s2.length() && s2.charAt(index2) == s3.charAt(index3)) {
            result |= dp(s1, s2, s3, index1, index2 + 1, memo);
        }

        memo[index1][index2] = result;
        return result;
    }
}
