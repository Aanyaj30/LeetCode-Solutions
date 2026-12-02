// ==========================================================
// 258. Add Digits
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 2 ms (Beats 49%)
// Memory     : 42.2 MB (Beats 60%)
// Link       : https://leetcode.com/problems/add-digits/
// ==========================================================

class Solution {
    public int addDigits(int num) {
        if (num == 0) return 0;
        return 1 + (num - 1) % 9;
    }
}
