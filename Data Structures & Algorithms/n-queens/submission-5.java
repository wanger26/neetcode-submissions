class Solution {

    List<List<String>> result;
    boolean[] colUsed;
    Set<Integer> topLeftDigonalUsed;
    Set<Integer> topRightDigonalUsed;

    public List<List<String>> solveNQueens(int n) {
        result = new ArrayList<>();
        colUsed = new boolean[n];
        topLeftDigonalUsed = new HashSet<>();
        topRightDigonalUsed = new HashSet<>();

        char[][] board = new char[n][n];
        for(int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        backtracking(board, n, 0);
        return result;
    }

    private void backtracking(char[][] board, int n, int row) {
        if(row == n) {
            List<String> boardString = new ArrayList<>();
            for(int i = 0; i < n; i++) {
                boardString.add(new String(board[i]));
            }
            result.add(boardString);
            return;
        }

        for(int j = 0; j < n; j++) {
            int topLeftDiagonal = row - j;
            int topRightDiagonal = row + j;
            if(colUsed[j] || topLeftDigonalUsed.contains(topLeftDiagonal) || topRightDigonalUsed.contains(topRightDiagonal)) {
                continue;
            }

            board[row][j] = 'Q';
            colUsed[j] = true;
            topLeftDigonalUsed.add(topLeftDiagonal);
            topRightDigonalUsed.add(topRightDiagonal);

            backtracking(board, n, row + 1);

            board[row][j] = '.';
            colUsed[j] = false;
            topLeftDigonalUsed.remove(topLeftDiagonal);
            topRightDigonalUsed.remove(topRightDiagonal);
        }
    }
}
