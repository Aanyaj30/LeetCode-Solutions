// ==========================================================
// 441. Arranging Coins
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 7 ms (Beats 30%)
// Memory     : 42.3 MB (Beats 44%)
// Link       : https://leetcode.com/problems/arranging-coins/
// ==========================================================

class Solution {
    public int arrangeCoins(int n) {
        int count = 0;
        int row = 1;

        while(n >= row) {
            n -= row;
            count++;
            row++;
        }

        return count;
    }
}