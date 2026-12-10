class Solution {
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (backtrack(0, r, c, board, word)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean backtrack(int idx, int r, int c, char[][] board, String word) {
        if (idx == word.length()) {
            return true;
        }
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length
            || word.charAt(idx) != board[r][c]) {
            return false;
        }
        char temp = board[r][c];
        board[r][c] = '#';
        boolean res = backtrack(idx + 1, r + 1, c, board, word)
            || backtrack(idx + 1, r - 1, c, board, word)
            || backtrack(idx + 1, r, c + 1, board, word)
            || backtrack(idx + 1, r, c - 1, board, word);
        board[r][c] = temp;

        return res;
    }
}