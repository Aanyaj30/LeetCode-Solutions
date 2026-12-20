// ==========================================================
// 2104. Sum of Subarray Ranges
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 18 ms (Beats 64%)
// Memory     : 45.6 MB (Beats 91%)
// Link       : https://leetcode.com/problems/sum-of-subarray-ranges/
// ==========================================================

class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        int n = nums.length;
        for(int i=0; i<nums.length; i++){
            long mx = nums[i];
            long mn = nums[i];
            for(int j=i; j<n; j++){
                mx = Math.max(mx, nums[j]);
                mn = Math.min(mn, nums[j]);
                sum += mx-mn;
            }
        }
        return sum;
    }
}