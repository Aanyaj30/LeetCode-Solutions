// ==========================================================
// 11. Container With Most Water
// Difficulty : Medium
// Language   : Java
// Solution   : #2
// Runtime    : 6 ms (Beats 11%)
// Memory     : 76.4 MB (Beats 95%)
// Link       : https://leetcode.com/problems/container-with-most-water/
// ==========================================================

class Solution {
    public int maxArea(int[] height) {
        int i = 0;
        int j = height.length - 1;
        int ans = 0;

        while (i < j) {
            int minBoundary = Math.min(height[i], height[j]);
            int area = minBoundary * (j - i);
            ans = Math.max(ans, area);
            if (height[i] < height[j]) {
                i++;
            } else {
                j--;
            }
        }

        return ans;
    }
}
