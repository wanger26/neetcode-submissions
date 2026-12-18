class Solution {
    public int maxEnvelopes(int[][] envelopes) {

        // [[2,100],[3,200],[4,300],[5,250],[5,400],[5,500],[6,360],[6,370],[7,380]]
        //            
        Arrays.sort(envelopes, (a,b) -> {
            int result = a[0] - b[0];
            if(result == 0) {
                return a[1] - b[1];
            }
            return result;
        });

        int result = 0;
        int[] memo = new int[envelopes.length];
        for (int i = 0; i < envelopes.length; i++) {
            result = Math.max(result, dp(envelopes, i, memo));
        }

        return result;
    }

    private int dp(int[][] envelopes, int index, int[] memo) {
        if(index == envelopes.length) {
            return 0;
        } else if (memo[index] != 0) {
            return memo[index];
        }

        int result = 1;
        for(int i = index + 1; i < envelopes.length; i++) {
            
            // Try using envelope
            if(envelopes[index][0] < envelopes[i][0] && envelopes[index][1] < envelopes[i][1]) {
                result = Math.max(result, 1 + dp(envelopes, i, memo));
            }
        }

        memo[index] = result;

        return result;
    }
}