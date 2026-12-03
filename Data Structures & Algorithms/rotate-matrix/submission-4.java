class Solution {
    public void rotate(int[][] matrix) {
        int left = 0;
        int right = matrix[0].length - 1;
        int top = 0;
        int bottom = matrix.length - 1;

        while (top < bottom) {
            for (int i = 0; i < (right - left); i++) {
                int leftTop = matrix[top][left + i];
                int rightTop = matrix[top+i][right];
                int rightBottom = matrix[bottom][right - i];
                int leftBottom = matrix[bottom-i][left];

                matrix[top][left + i] = leftBottom;
                matrix[top+i][right] = leftTop;
                matrix[bottom][right - i] = rightTop;
                matrix[bottom-i][left] = rightBottom;
            }
            top++;
            left++;
            bottom--;
            right--;
        }
    }
}
