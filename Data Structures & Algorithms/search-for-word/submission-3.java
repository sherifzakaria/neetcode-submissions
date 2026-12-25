class Solution {
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;
        for (int c = 0; c < cols; c++) {
            for (int r = 0; r < rows; r++) {
                if (backtrack(c, r, board, word, new boolean[rows][cols], new StringBuilder())) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean backtrack(
        int x, int y, char[][] board, String word, boolean[][] visited, StringBuilder builder) {
        if (builder.length() == word.length()) {
            if (word.equals(builder.toString())) {
                return true;
            } else {
                return false;
            }
        }
        if (x < 0 || x > board[0].length - 1 || y < 0 || y > board.length - 1 || visited[y][x]) {
            return false;
        }
        char curr = board[y][x];
        builder.append(curr);
        visited[y][x] = true;
        boolean right = backtrack(x + 1, y, board, word, visited, builder);
        boolean left = backtrack(x - 1, y, board, word, visited, builder);
        boolean down = backtrack(x, y + 1, board, word, visited, builder);
        boolean up = backtrack(x, y - 1, board, word, visited, builder);
        builder.deleteCharAt(builder.length() - 1);
        visited[y][x] = false;
        return right || left || down || up;
    }
}
