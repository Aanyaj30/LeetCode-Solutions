// ==========================================================
// 1550. Three Consecutive Odds
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 43.7 MB (Beats 28%)
// Link       : https://leetcode.com/problems/three-consecutive-odds/
// ==========================================================

class Solution {
    public boolean threeConsecutiveOdds(int[] arr) {
        int i=0;
        while(i<arr.length-2){
            if(arr[i]%2 != 0 && arr[i+1]%2 != 0 && arr[i+2]%2 !=0){
                return true;
            }
            i++;
        }
        return false;
    }
}