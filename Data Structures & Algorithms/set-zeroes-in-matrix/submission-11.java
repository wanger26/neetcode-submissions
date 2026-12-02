class Solution {
    public void setZeroes(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        boolean firstColIsZero = false;
        for (int i = 0; i < n; i++) {
            if (matrix[i][0] == 0) {
                firstColIsZero = true;
            }
        }

        boolean firstRowIsZero = false;
        for (int j = 0; j < m; j++) {
            if (matrix[0][j] == 0) {
                firstRowIsZero = true;
            }
        }

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m && matrix[i][0] == 0; j++) {
                matrix[i][j] = 0;
            }
        }

        for (int j = 1; j < m; j++) {
            for (int i = 1; i < n && matrix[0][j] == 0; i++) {
                matrix[i][j] = 0;
            }
        }

        for (int i = 0; i < n && firstColIsZero; i++) {
            matrix[i][0] = 0;
        }

        for (int j = 0; j < m && firstRowIsZero; j++) {
            matrix[0][j] = 0;
        }
        
    }
}
