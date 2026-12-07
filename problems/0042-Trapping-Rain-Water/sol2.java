// ==========================================================
// 42. Trapping Rain Water
// Difficulty : Hard
// Language   : Java
// Solution   : #2
// Runtime    : 1 ms (Beats 94%)
// Memory     : 47.2 MB (Beats 60%)
// Link       : https://leetcode.com/problems/trapping-rain-water/
// ==========================================================

class Solution {
    public int trap(int[] height) {
        int answer=0, left=0, right=height.length-1, leftMax=0, rightMax=0;
        while(left<right){
            if(height[left] <= height[right]){
                //left part
                if(leftMax >= height[left]){
                    answer += leftMax - height[left];
                }else{
                    leftMax = height[left];
                }
                left++;
            }else{
                //right part
                if(rightMax >= height[right]){
                    answer += rightMax - height[right];
                }else{
                    rightMax = height[right];
                }
                right--;
            }
        }
        return answer;
    }
}