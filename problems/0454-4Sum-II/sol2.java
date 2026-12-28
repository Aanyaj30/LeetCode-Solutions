// ==========================================================
// 454. 4Sum II
// Difficulty : Medium
// Language   : Java
// Solution   : #2
// Runtime    : 109 ms (Beats 85%)
// Memory     : 46.3 MB (Beats 65%)
// Link       : https://leetcode.com/problems/4sum-ii/
// ==========================================================

class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int a : nums1) {
            for (int b : nums2) {
                int sum = a + b;
                map.put(sum, map.getOrDefault(sum, 0) + 1);
            }
        }

        int count = 0;

        for (int c : nums3) {
            for (int d : nums4) {
                count += map.getOrDefault(-(c + d), 0);
            }
        }

        return count;
    }
}