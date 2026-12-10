class Solution {
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;
        boolean[][] visited = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (backtrack(0, r, c, board, visited, word)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean backtrack(
        int idx, int r, int c, char[][] board, boolean[][] visited, String word) {
        if (idx == word.length()) {
            return true;
        }
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length || visited[r][c]
            || word.charAt(idx) != board[r][c]) {
            return false;
        }
        visited[r][c] = true;
        boolean res = backtrack(idx + 1, r + 1, c, board, visited, word)
            || backtrack(idx + 1, r - 1, c, board, visited, word)
            || backtrack(idx + 1, r, c + 1, board, visited, word)
            || backtrack(idx + 1, r, c - 1, board, visited, word);
        visited[r][c] = false;

        return res;
    }
}