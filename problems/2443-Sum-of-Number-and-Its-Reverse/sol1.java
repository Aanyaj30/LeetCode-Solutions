// ==========================================================
// 2443. Sum of Number and Its Reverse
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 77 ms (Beats 96%)
// Memory     : 42.1 MB (Beats 28%)
// Link       : https://leetcode.com/problems/sum-of-number-and-its-reverse/
// ==========================================================

class Solution {

    private int reverse(int n) {
        int rev = 0;
        while(n > 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n /= 10;
        }
        return rev;
    }

    public boolean sumOfNumberAndReverse(int num) {
        for(int i = num/2; i <= num; i++) {
            if(i + reverse(i) == num) {
                return true;
            }
        }

        return false;
    }
}