class Solution {
    public int maximalSquare(char[][] matrix) {
        // 1 1 1
        // 1 1 1
        // 1 1 1
        int n = matrix.length;
        int m = matrix[0].length;

        int result = 0;
        boolean[][] visited = new boolean[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (matrix[i][j] == '1' && !visited[i][j]) {
                    int width = bfs(matrix, i, j, visited);
                    result = Math.max(result, width * width);
                }
            }
        }

        return result;
    }

    private int bfs(char[][] matrix, int i, int j, boolean[][] visited) {
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[] {i, j});
        visited[i][j] = true;

        int n = matrix.length;
        int m = matrix[0].length;

        int width = 0;
        boolean canExpand = true;
        while (!queue.isEmpty() && canExpand) {
            width++;
            int intialSize = queue.size();
            for (int k = 0; k < intialSize && canExpand; k++) {
                int[] node = queue.poll();
                int currentI = node[0];
                int currentJ = node[1];
                if (currentI + 1 == n || currentJ + 1 == m || matrix[currentI + 1][currentJ] != '1'
                    || matrix[currentI][currentJ + 1] != '1'
                    || matrix[currentI + 1][currentJ + 1] != '1') {
                    canExpand = false;
                } else {
                    if (!visited[currentI + 1][currentJ]) {
                        visited[currentI + 1][currentJ] = true;
                        queue.add(new int[] {currentI + 1, currentJ});
                    }

                    if (!visited[currentI][currentJ + 1]) {
                        visited[currentI][currentJ + 1] = true;
                        queue.add(new int[] {currentI, currentJ + 1});
                    }

                    if (!visited[currentI + 1][currentJ + 1]) {
                        visited[currentI + 1][currentJ + 1] = true;
                        queue.add(new int[] {currentI + 1, currentJ + 1});
                    }
                }
            }
        }

        return width;
    }
}