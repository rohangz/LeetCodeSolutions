package problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Problem51NQueens {

    private boolean canPlaceQueen(char[][] board, int r, int c) {
        // row wise check
        for (int i = 0; i < r; i++) {
            if (board[i][c] == 'Q') {
                return false;
            }
        }
        // left diagonal check
        for (int i = r - 1, j = c - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }
        // right diagonal check
        for (int i = r - 1, j = c + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }
        return true;
    }

    private List<String> convertBoardToResult(char[][] board) {
        List<String> resultBoard = new ArrayList<>();
        for (char[] chars : board) {
            resultBoard.add(new String(chars));
        }
        return resultBoard;
    }

    private void constructResult(List<List<String>> result, char[][] board, int level) {
        if (level == board.length) {
            result.add(convertBoardToResult(board));
            return;
        }
        for (int j = 0; j < board.length; j++) {
            if (canPlaceQueen(board, level, j)) {
                board[level][j] = 'Q';
                constructResult(result, board, level + 1);
                board[level][j] = '.';
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for (char[] chars : board) {
            Arrays.fill(chars, '.');
        }
        List<List<String>> result = new ArrayList<>();
        constructResult(result, board, 0);
        return result;
    }
}
