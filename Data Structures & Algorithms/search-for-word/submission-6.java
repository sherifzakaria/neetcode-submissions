class Solution {
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (backtrack(c, r, board, word, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean backtrack(int x, int y, char[][] board, String word, int idx) {
        if (x < 0 || x > board[0].length - 1 || y < 0 || y > board.length - 1 || board[y][x] == '#'
            || board[y][x] != word.charAt(idx)) {
            return false;
        }
        if (word.length() - 1 == idx) {
            return true;
        }

        char temp = board[y][x];
        board[y][x] = '#';
        if (backtrack(x + 1, y, board, word, idx + 1))
            return true;
        if (backtrack(x - 1, y, board, word, idx + 1))
            return true;
        if (backtrack(x, y + 1, board, word, idx + 1))
            return true;
        if (backtrack(x, y - 1, board, word, idx + 1))
            return true;

        board[y][x] = temp;
        return false;
    }
}
