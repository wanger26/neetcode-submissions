class Solution {
    public int minSteps(int n) {
        int[][] memo = new int[n][n];
        for(int i = 0; i < n; i++) {
            Arrays.fill(memo[i], -1);
        }

        return dp(n, 1, 0, memo);
    }

    private int dp(int n, int textEditor, int clipboard, int[][] memo) {
        if(n == textEditor) {
            return 0;
        } else if(memo[textEditor][clipboard] != -1) {
            return memo[textEditor][clipboard];
        }

        int result = Integer.MAX_VALUE;
        // Option 1: Paste Clipboard
        if(textEditor + clipboard <= n && clipboard > 0) {
            int pasteResult = dp(n, textEditor + clipboard, clipboard, memo);

            if(pasteResult != Integer.MAX_VALUE) {
                result = 1 + pasteResult;
            }
        }

        // Option 2: Copy current text editor
        if(textEditor != clipboard) {
            int copyResult = dp(n, textEditor, textEditor, memo);
            if(copyResult != Integer.MAX_VALUE) {
                result = Math.min(result, 1 + copyResult);
            }
        }

        memo[textEditor][clipboard] = result;

        return result;
    }
}
