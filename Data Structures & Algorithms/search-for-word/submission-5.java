class Solution {
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;
        boolean[][] visited = new boolean[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (backtrack(c, r, board, word, visited, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean backtrack(
        int x, int y, char[][] board, String word, boolean[][] visited, int idx) {
        if (x < 0 || x > board[0].length - 1 || y < 0 || y > board.length - 1 || visited[y][x]
            || board[y][x] != word.charAt(idx)) {
            return false;
        }
        if (word.length() - 1 == idx) {
            return true;
        }

        visited[y][x] = true;
        if (backtrack(x + 1, y, board, word, visited, idx + 1))
            return true;
        if (backtrack(x - 1, y, board, word, visited, idx + 1))
            return true;
        if (backtrack(x, y + 1, board, word, visited, idx + 1))
            return true;
        if (backtrack(x, y - 1, board, word, visited, idx + 1))
            return true;

        visited[y][x] = false;
        return false;
    }
}
