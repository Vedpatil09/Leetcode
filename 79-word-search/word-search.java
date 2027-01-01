
class Solution {
    public boolean exist(char[][] board, String word) {

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {

                if (board[i][j] == word.charAt(0)) {
                    if (f(board, word, i, j, 0)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public boolean f(char[][] board, String word,
                     int row, int col, int index) {

        // Word completely matched
        if (index == word.length()) {
            return true;
        }

        // Boundary condition
        if (row < 0 || row >= board.length ||
            col < 0 || col >= board[0].length) {
            return false;
        }

        // Character mismatch or already visited
        if (board[row][col] != word.charAt(index)) {
            return false;
        }

        // Mark current cell as visited
        char temp = board[row][col];
        board[row][col] = '#';

        // Explore four directions
        boolean found =
            f(board, word, row, col + 1, index + 1) ||
            f(board, word, row, col - 1, index + 1) ||
            f(board, word, row + 1, col, index + 1) ||
            f(board, word, row - 1, col, index + 1);

        // Backtrack
        board[row][col] = temp;

        return found;
    }
}
