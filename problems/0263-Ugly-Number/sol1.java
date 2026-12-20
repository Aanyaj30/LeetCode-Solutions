// ==========================================================
// 263. Ugly Number
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 39%)
// Memory     : 42.1 MB (Beats 51%)
// Link       : https://leetcode.com/problems/ugly-number/
// ==========================================================

class Solution {
    public boolean isUgly(int n) {
        if(n<1) return false;
        while(n>1){
            if(n%2==0){
                n/=2;
            }else if(n%3 == 0){
                n/=3;
            }else if(n%5==0){
                n/=5;
            }else{
                return false;
            }
        }
        return true;
    }
}