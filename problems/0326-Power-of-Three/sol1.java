// ==========================================================
// 326. Power of Three
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 25 ms (Beats 38%)
// Memory     : 45.5 MB (Beats 42%)
// Link       : https://leetcode.com/problems/power-of-three/
// ==========================================================

class Solution {
    public boolean isPowerOfThree(int n) {

        if(n<=0) return false;

        while(n%3 == 0){
            n = n/3;
        }
        return n==1;
        
    }
}