// ==========================================================
// 3732. Maximum Product of Three Elements After One Replacement
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 5 ms (Beats 95%)
// Memory     : 96.8 MB (Beats 38%)
// Link       : https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/
// ==========================================================

class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0;
        long max2 = 0;

        for (int num : nums) {
            long abs = Math.abs((long) num);

            if (abs >= max1) {
                max2 = max1;
                max1 = abs;
            } else if (abs > max2) {
                max2 = abs;
            }
        }

        return max1 * max2 * 100000;
    }
}
