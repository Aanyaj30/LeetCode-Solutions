// ==========================================================
// 292. Nim Game
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 41.3 MB (Beats 89%)
// Link       : https://leetcode.com/problems/nim-game/
// ==========================================================

class Solution {
    public boolean canWinNim(int n) {
        return n % 4 != 0;
    }
}