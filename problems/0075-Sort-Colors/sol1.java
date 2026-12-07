// ==========================================================
// 75. Sort Colors
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 42.7 MB (Beats 94%)
// Link       : https://leetcode.com/problems/sort-colors/
// ==========================================================

class Solution {
    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public void sortColors(int[] nums) {
        int i=0;
        int left=0;
        int right = nums.length-1;
        while(i<=right){
            if(nums[i] == 0){
                swap(nums, left, i);
                left++;
                i++;
            }else if(nums[i] == 2){
                swap(nums, i, right);
                right--;
            }else{
                i++;
            }        
        }
    }
}