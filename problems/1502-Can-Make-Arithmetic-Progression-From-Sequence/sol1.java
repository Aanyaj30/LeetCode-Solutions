// ==========================================================
// 1502. Can Make Arithmetic Progression From Sequence
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 6 ms (Beats 19%)
// Memory     : 43.8 MB (Beats 38%)
// Link       : https://leetcode.com/problems/can-make-arithmetic-progression-from-sequence/
// ==========================================================

class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
        Arrays.sort(arr);
        int gap = arr[1] - arr[0];
        for(int i=2; i<arr.length; i++){
            if(arr[i] - arr[i-1] != gap){
                return false;
            }
        }
        return true;
    }
}