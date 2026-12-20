// ==========================================================
// 1015. Smallest Integer Divisible by K
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 3 ms (Beats 39%)
// Memory     : 41.7 MB (Beats 37%)
// Link       : https://leetcode.com/problems/smallest-integer-divisible-by-k/
// ==========================================================

class Solution {
    public int smallestRepunitDivByK(int k) {
        if(k%2 == 0 || k%5 == 0) return -1;
        int rem = 0;
        for(int i=1; i<=k; i++){
            rem = (rem*10+1)%k;
            if(rem == 0){
                return i;
            }
        }
        return -1;
    }
}