// ==========================================================
// 342. Power of Four
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 97%)
// Memory     : 42.2 MB (Beats 52%)
// Link       : https://leetcode.com/problems/power-of-four/
// ==========================================================

class Solution {
    public boolean isPowerOfFour(int n) {
        if (n <= 0) return false;

        while (n % 4 == 0) {
            n = n / 4;
        }
        return n == 1;
    }
}
