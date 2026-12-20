// ==========================================================
// 2485. Find the Pivot Integer
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 100%)
// Memory     : 42.1 MB (Beats 22%)
// Link       : https://leetcode.com/problems/find-the-pivot-integer/
// ==========================================================

class Solution {
    public int pivotInteger(int n) {
        int startSum = n*(n+1)/2;
        int x = n;
        int endSum = x;
        while(startSum >= endSum){
            if(startSum == endSum){
                return x;
            }else if(startSum>endSum){
                startSum -= x;
                x-=1;
                endSum += x;
            }
        }
        return -1;
    }
}