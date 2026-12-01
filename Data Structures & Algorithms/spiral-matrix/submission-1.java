class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        // l = 2, r = 2, u = 2, d = 1
        // 1,2,3,4]
        // 5,6,7,8]
        // 9,10,11,12]
        int n = matrix.length;
        int m = matrix[0].length;

        int left = 0;
        int right = m - 1;
        int up = 0;
        int down = n - 1;

        List<Integer> result = new ArrayList<>();
        while (result.size() < n * m) {
            for (int j = left; j <= right; j++) {
                result.add(matrix[up][j]);
            }
            up++;

            for (int i = up; i <= down && left <= right; i++) {
                result.add(matrix[i][right]);
            }
            right--;

            for (int j = right; j >= left && up <= down; j--) {
                result.add(matrix[down][j]);
            }
            down--;

            for (int i = down; i >= up && left <= right; i--) {
                result.add(matrix[i][left]);
            }
            left++;
        }

        return result;
    }
}
