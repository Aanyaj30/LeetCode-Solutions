// ==========================================================
// 37. Sudoku Solver
// Difficulty : Hard
// Language   : Java
// Solution   : #1
// Runtime    : 200 ms (Beats 74%)
// Memory     : 42.5 MB (Beats 23%)
// Link       : https://leetcode.com/problems/sudoku-solver/
// ==========================================================

class Solution {

    private boolean isSafe(char[][] board, int row, int col, char digit){
        //column
        for(int i=0; i<9; i++){
            if(board[i][col] == digit){
                return false;
            }
        }
        //row
        for(int j=0; j<9; j++){
            if(board[row][j] == digit){
                return false;
            }
        }

        int sr = (row/3)*3;
        int sc = (col/3)*3;

        for(int i=sr; i<sr+3; i++){
            for(int j=sc; j<sc+3; j++){
                if(board[i][j] == digit){
                    return false;
                }
            }
        }

        return true;
    }

    private boolean sudokuSolver(char[][] board, int row, int col){
        //base condition
        if(row == 9){
            return true;
        }
        //recursion
        int nextRow = row;
        int nextCol = col + 1;
        if(col + 1 == 9){
            nextRow = row + 1;
            nextCol = 0;
        }
        if(board[row][col] != '.'){
            return sudokuSolver(board, nextRow, nextCol);
        }
        for(int digit = 1; digit <= 9; digit++){
            char ch = (char)(digit + '0');
            if(isSafe(board, row, col, ch)){
                board[row][col] = ch;
                
                // solution exist
                if(sudokuSolver(board, nextRow, nextCol)){
                    return true;
                }
                board[row][col] = '.';
            }
        }
        return false;
    }

    public void solveSudoku(char[][] board) {
        sudokuSolver(board, 0, 0);
    }
}