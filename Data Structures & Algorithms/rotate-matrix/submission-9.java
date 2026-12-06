class Solution {
    public void rotate(int[][] matrix) {

        /*

        [5,1,9,11],
        [2,4,8,10],
        [13,3,6,7],
        [15,14,12,16]
        
        [15,13,2,5],
        [14,4,8,1],
        [12,3,6,9],
        [16,7,10,11]


        [15,13,2,5],
        [14,3,4,1],
        [12,6,8,9],
        [16,7,10,11]
        */
        int n = matrix.length;

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom) {
            for (int i = 0; left + i < right; i++) {
                int topLeft = matrix[top][left + i];
                int topRight = matrix[top+i][right];
                int bottomRight = matrix[bottom][right-i];
                int bottomLeft = matrix[bottom-i][left];

                matrix[top][left + i] = bottomLeft;
                matrix[top+i][right] = topLeft;
                matrix[bottom][right-i] = topRight;
                matrix[bottom-i][left] = bottomRight;
            }
            left++;
            right--;
            top++;
            bottom--;
        }
    }
}
