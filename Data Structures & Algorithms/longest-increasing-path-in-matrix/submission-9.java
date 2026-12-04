class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        int[][] memo = new int[n][m];

        int result = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                result = Math.max(result, dp(matrix, i, j, memo));
            }
        }

        return result;
    }

    private int dp(int[][] matrix, int i, int j, int[][] memo) {

        if(memo[i][j] != 0) {
            return memo[i][j];
        }

        int result = 1;

        int currentValue = matrix[i][j];
        if(isValid(matrix, i-1, j, currentValue)) {
            result = Math.max(result, 1 + dp(matrix, i-1, j, memo));
        }

        if(isValid(matrix, i+1, j, currentValue)) {
            result = Math.max(result, 1 + dp(matrix, i+1, j, memo));
        }

        if(isValid(matrix, i, j-1, currentValue)) {
            result = Math.max(result, 1 + dp(matrix, i, j-1, memo));
        }

        if(isValid(matrix, i, j+1, currentValue)) {
            result = Math.max(result, 1 + dp(matrix, i, j+1, memo));
        }

        memo[i][j] = result;
        return result;
    }

    private boolean isValid(int[][] matrix, int i, int j, int prevValue) {
        return !(i < 0 || j < 0 || i == matrix.length || j == matrix[0].length || matrix[i][j] <= prevValue);
    }

}