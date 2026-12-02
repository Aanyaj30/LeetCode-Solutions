// ==========================================================
// 7. Reverse Integer
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 47%)
// Memory     : 42.1 MB (Beats 74%)
// Link       : https://leetcode.com/problems/reverse-integer/
// ==========================================================

class Solution {
    public int reverse(int x) {
        int rev = 0;
        while (x != 0) {

            int d = x % 10;
            x /= 10;

            if (rev > Integer.MAX_VALUE / 10 ||
                (rev == Integer.MAX_VALUE / 10 && d > 7)) {
                return 0;
            }

            if (rev < Integer.MIN_VALUE / 10 ||
                (rev == Integer.MIN_VALUE / 10 && d < -8)) {
                return 0;
            }

            rev = rev * 10 + d;
        }
        return rev;
    }
}
