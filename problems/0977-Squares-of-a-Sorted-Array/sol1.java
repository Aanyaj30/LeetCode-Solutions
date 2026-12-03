// ==========================================================
// 977. Squares of a Sorted Array
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 100%)
// Memory     : 46.6 MB (Beats 81%)
// Link       : https://leetcode.com/problems/squares-of-a-sorted-array/
// ==========================================================

class Solution {
    public int[] sortedSquares(int[] nums) {
        int arr[] = new int[nums.length];
        int first = 0;
        int last = nums.length-1;
        for(int i=nums.length-1; i>=0; i--){
            if(Math.abs(nums[first]) >= nums[last]){
                arr[i] = nums[first] * nums[first];
                first++;
            }else{
                arr[i] = nums[last]*nums[last];
                last--;
            }
        }
        return arr;
    }
}