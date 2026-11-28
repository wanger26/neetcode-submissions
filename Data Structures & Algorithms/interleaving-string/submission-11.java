class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {

        // Time: O(m*n)
        // Space: O(m*n)
        int n = s1.length();
        int m = s2.length();
        int k = s3.length();

        if (n + m != k) {
            return false;
        }

        Boolean[][][] memo = new Boolean[n+1][m+1][3];

        return dp(s1, s2, s3, 0, 0, 0, memo);
    }

    private boolean dp(String s1, String s2, String s3, int index1, int index2, int prevSChoosen, Boolean[][][] memo) {
        if(index1 == s1.length() && index2 == s2.length()) {
            return true;
        } else if (memo[index1][index2][prevSChoosen] != null) {
            return memo[index1][index2][prevSChoosen];
        }

        int index3 = index1 + index2;
        boolean result = false;
        // Option 1: Take s1 if possible
        if(prevSChoosen != 1) {
            int i = 0;
            while(index1 + i < s1.length() && s1.charAt(index1 + i) == s3.charAt(index3 + i) && !result) {
                result = dp(s1, s2, s3, index1 + i + 1, index2, 1, memo);
                i++;
            }
        }

        // Option 2: Take s2 if possible
        if(prevSChoosen != 2) {
            int i = 0;
            while(index2 + i < s2.length() && s2.charAt(index2 + i) == s3.charAt(index3 + i) && !result) {
                result = dp(s1, s2, s3, index1, index2 + i + 1, 2, memo);
                i++;
            }
        }

        memo[index1][index2][prevSChoosen] = result;
        return result;
    }
}
