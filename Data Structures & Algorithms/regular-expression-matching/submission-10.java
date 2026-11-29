class Solution {
    public boolean isMatch(String s, String p) {
        // Time: O(n*m)
        // Space: O(n*m)
        return dp(s, p, 0, 0, new Boolean[s.length()+1][p.length()]);
    }

    private boolean dp(String s, String p, int sIndex, int pIndex, Boolean[][] memo) {
        if(pIndex == p.length()) {
            return sIndex == s.length();
        } else if (memo[sIndex][pIndex] != null) {
            return memo[sIndex][pIndex];
        }

        char characterP = p.charAt(pIndex);
        boolean match = sIndex < s.length() && (characterP == '.' || s.charAt(sIndex) == characterP);

        char nextPCharacter = pIndex + 1 < p.length() ? p.charAt(pIndex + 1) : ' ';

        boolean result = false;
        if(nextPCharacter == '*') {
            // Option 1: Match 0 times
            result = dp(s, p, sIndex, pIndex + 2, memo);

            // Option 2: Match 1 or more times
            result = result || (match && dp(s, p, sIndex + 1, pIndex, memo));
        } else {
            result = match && dp(s, p, sIndex + 1, pIndex + 1, memo);
        }

        memo[sIndex][pIndex] = result;

        return result;
    }
}
