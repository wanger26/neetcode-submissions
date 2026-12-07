class Solution {
    public boolean isMatch(String s, String p) {
        Boolean[][] memo =  new Boolean[s.length()+1][p.length()];
        return dp(s, p, 0, 0, memo);
    }

    private boolean dp(String s, String p, int sIndex, int pIndex, Boolean[][] memo) {
        if (pIndex == p.length()) {
            return s.length() == sIndex;
        } else if (memo[sIndex][pIndex] != null) {
            return memo[sIndex][pIndex];
        }

        char pChar = p.charAt(pIndex);
        boolean match = sIndex < s.length() && (pChar == '.' || pChar == s.charAt(sIndex));

        boolean result = false;
        if (pIndex + 1 < p.length() && p.charAt(pIndex + 1) == '*') {
            // Option 1: Match it Zero times
            result = dp(s, p, sIndex, pIndex + 2, memo);

            // Option 2: Match it 1 or more times
            result |= match && dp(s, p, sIndex + 1, pIndex, memo);
        } else if (match) {
            result = dp(s, p, sIndex + 1, pIndex + 1, memo);
        }

        memo[sIndex][pIndex] = result;

        return result;
    }
}
