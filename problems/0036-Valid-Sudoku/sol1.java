// ==========================================================
// 36. Valid Sudoku
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 92%)
// Memory     : 46.2 MB (Beats 31%)
// Link       : https://leetcode.com/problems/valid-sudoku/
// ==========================================================

class Solution {
    public boolean isValidSudoku(char[][] board) {

        boolean[][] row = new boolean[9][9];
        boolean[][] col = new boolean[9][9];
        boolean[][] box = new boolean[9][9];

        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){

                if(board[i][j] == '.') {
                    continue;
                }

                int num = board[i][j] - '1';
                int boxIndex = (i/3) * 3 + (j/3);

                if(row[i][num] || col[j][num] || box[boxIndex][num]) {
                    return false;
                }
                row[i][num] = true;
                col[j][num] = true;
                box[boxIndex][num] = true;
            }
        }
        return true;
    }
}