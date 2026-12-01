class Solution {
    private static final int[][] DIRECTIONS = new int[][] {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    public boolean exist(char[][] board, String word) {

        // Time: O(m*4^n) where n is the length of word and m is the size of the board
        // Space: O(min(m+n))
        int n = board.length;
        int m = board[0].length;

        boolean[][] visited = new boolean[n][m];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(board[i][j] == word.charAt(0) && dfs(board, word, 0, i, j, visited)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean dfs(char[][] board, String word, int wordIndex, int i, int j, boolean[][] visited) {
        if (wordIndex == word.length()) {
            return true;
        } else if (i < 0 || i == board.length || j < 0 || j == board[0].length || visited[i][j]
            || board[i][j] != word.charAt(wordIndex)) {
            return false;
        }

        visited[i][j] = true;

        for (int[] direction : DIRECTIONS) {
            if (dfs(board, word, wordIndex + 1, i + direction[0], j + direction[1], visited)) {
                return true;
            }
        }

        visited[i][j] = false;

        return false;
    }
}
