// ==========================================================
// 2256. Minimum Average Difference
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 5 ms (Beats 92%)
// Memory     : 92.4 MB (Beats 43%)
// Link       : https://leetcode.com/problems/minimum-average-difference/
// ==========================================================

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0, leftSum = 0, minDiff = Long.MAX_VALUE;
        int ans = 0;

        for (int num : nums) {
            totalSum += num;
        }

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];

            long leftAvg = leftSum / (i + 1);
            long rightAvg = (n - i - 1 == 0) ? 0 : (totalSum - leftSum) / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }
        return ans;
    }
}
