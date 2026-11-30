class Solution {
    public int minDistance(String word1, String word2) {

        int n = word1.length();
        int m = word2.length();
        int[][] memo = new int[n][m];
        for(int i = 0; i < n; i++) {
            Arrays.fill(memo[i], -1);
        }
        return dp(word1, word2, 0, 0, memo);
    }

    private int dp(String word1, String word2, int word1Index, int word2Index, int[][] memo) {
        if(word2Index == word2.length()) {
            return word1.length() - word1Index;
        } else if (word1Index == word1.length()) {
            return word2.length() - word2Index;
        } else if (memo[word1Index][word2Index] != -1) {
            return memo[word1Index][word2Index];
        }

        int result = 0;
        if(word1.charAt(word1Index) == word2.charAt(word2Index)) {
            result = dp(word1, word2, word1Index + 1, word2Index + 1, memo);
        } else {
            // Option 1: Insert Character
            result = 1 + dp(word1, word2, word1Index, word2Index + 1, memo);

            // Option 2: Delete Character
            result = Math.min(result, 1 + dp(word1, word2, word1Index + 1, word2Index, memo));

            // Option 3: Replace Character
            result = Math.min(result, 1 + dp(word1, word2, word1Index + 1, word2Index + 1, memo));
        }

        memo[word1Index][word2Index] = result;
        return result;
    }
}
