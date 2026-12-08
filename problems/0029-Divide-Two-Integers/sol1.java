// ==========================================================
// 29. Divide Two Integers
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 67%)
// Memory     : 42 MB (Beats 74%)
// Link       : https://leetcode.com/problems/divide-two-integers/
// ==========================================================

class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);
        long ans = 0;

        while (a >= b) {
            long temp = b;
            long multiple = 1;

            while (a >= temp + temp) {
                temp += temp;
                multiple += multiple;
            }
            a -= temp;
            ans += multiple;
        }

        if ((dividend < 0) != (divisor < 0)) {
            ans = -ans;
        }

        return (int) ans;
    }
}
