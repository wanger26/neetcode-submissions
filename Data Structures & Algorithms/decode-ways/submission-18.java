class Solution {
    public int numDecodings(String s) {
        // 1 2
        // 1,2  or 12
        
        // 121
        // 1,2,1 or 12,1 or 1,21

        // 1201
        // 1,20,1

        int[] memo = new int[s.length()];
        Arrays.fill(memo, -1);

        return dp(s, 0, memo);
    }

    private int dp(String s, int index, int[] memo) {
        if(index == s.length()) {
            return 1;
        } else if (s.charAt(index) == '0') {
            return 0;
        } else if (memo[index] != -1) {
            return memo[index];
        }

        // Option 1: Take the current only
        int result = dp(s, index + 1, memo);

        // Option 2: Take the current plus the next
        if(index + 1 < s.length() && (s.charAt(index) == '1' || (s.charAt(index) == '2' && s.charAt(index+1) <= '6'))) {
            result += dp(s, index + 2, memo);
        }

        memo[index] = result;
        return result;
    }
}
