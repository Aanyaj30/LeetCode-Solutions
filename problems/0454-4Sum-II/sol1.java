// ==========================================================
// 454. 4Sum II
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 125 ms (Beats 28%)
// Memory     : 46.2 MB (Beats 88%)
// Link       : https://leetcode.com/problems/4sum-ii/
// ==========================================================

class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {

        Map<Long, Integer> map = new HashMap<>();
        int count = 0;

        for(int i=0; i<nums1.length; i++){
            for(int j=0; j<nums2.length; j++){
                long sum = (long) nums1[i] + nums2[j];
                map.put(sum, map.getOrDefault(sum, 0)+1);
            }
        }
        for(int k=0; k<nums3.length; k++){
            for(int l=0; l<nums4.length; l++){
                long sum = (long) nums3[k] + nums4[l];
                count += map.getOrDefault(-sum, 0);
            }
        }
        return count;
    }
}