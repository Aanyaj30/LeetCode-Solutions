// ==========================================================
// 231. Power of Two
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 59%)
// Memory     : 42.4 MB (Beats 10%)
// Link       : https://leetcode.com/problems/power-of-two/
// ==========================================================

class Solution {
    public boolean isPowerOfTwo(int n) {

        if(n<=0) return false;
        
        while(n%2 == 0){
            n = n/2;
        }
        return n == 1;
    }
}