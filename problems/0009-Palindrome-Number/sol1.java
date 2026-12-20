// ==========================================================
// 9. Palindrome Number
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 13 ms (Beats 99%)
// Memory     : 45.5 MB (Beats 50%)
// Link       : https://leetcode.com/problems/palindrome-number/
// ==========================================================

class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int  m=x;
        int num = 0;
        while(m!=0){
            int d = m%10;
            num = num*10+d;
            m = m/10;
        }
        if(num == x){
            return true;
        }
        return false;
    }
}