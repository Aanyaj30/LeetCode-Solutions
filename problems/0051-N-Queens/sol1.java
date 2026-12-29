// ==========================================================
// 51. N-Queens
// Difficulty : Hard
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 81%)
// Memory     : 46.2 MB (Beats 43%)
// Link       : https://leetcode.com/problems/n-queens/
// ==========================================================

class Solution {

    List<List<String>> result = new ArrayList<>();

    private boolean isSafe(char board[][], int row, int col){
        // vertical up
        for(int i=row-1; i>=0; i--){
            if(board[i][col] == 'Q'){
                return false;
            }
        }

        //left-diagonal up
        for(int i=row-1, j=col-1; i>=0 && j>=0; i--, j--){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        //right-diagonal up
        for(int i=row-1, j=col+1; i>=0 && j<board.length; i--, j++){
            if(board[i][j] == 'Q'){
                return false;
            }
        }
        return true;
    }

    private void addBoard(char[][] board) {

        List<String> currentBoard = new ArrayList<>();

        for(int i = 0; i < board.length; i++) {
            currentBoard.add(new String(board[i]));
        }
        result.add(currentBoard);
    }

    private void nQueens(char board[][], int row){
        if(row == board.length){
            addBoard(board);
            return;
        }

        //column loop
        for(int j=0; j<board.length; j++){
            if(isSafe(board, row, j)){
                board[row][j] = 'Q';
                nQueens(board, row + 1);
                board[row][j] = '.';
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {

        char board[][] = new char[n][n];
        for(int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }
        nQueens(board, 0);

        return result;
    }
}