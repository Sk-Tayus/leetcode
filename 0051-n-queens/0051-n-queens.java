class Solution {
    public boolean isSafe(int row, int col, char[][] board) {
        for (int j = 0; j < board.length; ++j) {
            if (board[row][j] == 'Q') {
                return false;
            }
        }

        for (int i = 0; i < board.length; ++i) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        int r = row;

        for (int c = col; c >= 0 && r >= 0; --r) {
            if (board[r][c] == 'Q') {
                return false;
            }

            --c;
        }

        r = row;

        for (int c = col; c < board.length && r >= 0; ++c) {
            if (board[r][c] == 'Q') {
                return false;
            }

            --r;
        }

        r = row;

        for (int c = col; c >= 0 && r < board.length; --c) {
            if (board[r][c] == 'Q') {
                return false;
            }

            ++r;
        }

        for (int c = col; c < board.length && r < board.length; ++r) {
            if (board[r][c] == 'Q') {
                return false;
            }

            ++c;
        }

        return true;
    }

    public void saveBoard(char[][] board, List<List<String>> allBoards) {
        String row = "";
        List<String> newBoard = new ArrayList();

        for (int i = 0; i < board.length; ++i) {
            row = "";

            for (int j = 0; j < board[0].length; ++j) {
                if (board[i][j] == 'Q') {
                    row = row + "Q";
                } else {
                    row = row + ".";
                }
            }

            newBoard.add(row);
        }

        allBoards.add(newBoard);
    }

    public void helper(char[][] board, List<List<String>> allBoards, int col) {
        if (col == board.length) {
            this.saveBoard(board, allBoards);
        } else {
            for (int row = 0; row < board.length; ++row) {
                if (this.isSafe(row, col, board)) {
                    board[row][col] = 'Q';
                    this.helper(board, allBoards, col + 1);
                    board[row][col] = '.';
                }
            }

        }
    }

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> allBoards = new ArrayList();
        char[][] board = new char[n][n];
        this.helper(board, allBoards, 0);
        return allBoards;
    }

}
