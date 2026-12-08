// ==========================================================
// 11. Container With Most Water
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 5 ms (Beats 84%)
// Memory     : 77.1 MB (Beats 24%)
// Link       : https://leetcode.com/problems/container-with-most-water/
// ==========================================================

class Solution {
    public int maxArea(int[] height) {
        int i = 0;
        int j = height.length-1;
        int n = height.length-1;
        int ans = 0;
        int minBoundary = 0;
        while(i<j){
            minBoundary = Math.min(height[i], height[j]);
            ans = Math.max(ans, minBoundary*n);
            n-=1;
            if(height[i] < height[j]){
                i++;
            }else{
                j--;
            }
        }
        return ans;
    }
}