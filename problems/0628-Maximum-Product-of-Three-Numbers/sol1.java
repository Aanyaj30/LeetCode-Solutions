// ==========================================================
// 628. Maximum Product of Three Numbers
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 16 ms (Beats 48%)
// Memory     : 47.6 MB (Beats 59%)
// Link       : https://leetcode.com/problems/maximum-product-of-three-numbers/
// ==========================================================

class Solution {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int productLast = nums[n-1] * nums[n-2] * nums[n-3];
        int productFirst = nums[0] * nums[1] * nums[n-1];
        return Math.max(productFirst, productLast);
    }
}
