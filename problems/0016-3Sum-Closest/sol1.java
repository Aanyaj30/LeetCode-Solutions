// ==========================================================
// 16. 3Sum Closest
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 18 ms (Beats 54%)
// Memory     : 44.9 MB (Beats 63%)
// Link       : https://leetcode.com/problems/3sum-closest/
// ==========================================================

class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        int i = 0;
        int closest = nums[0]+nums[1]+nums[2];

        while (i < n - 2) {

            int j = i + 1;
            int k = n - 1;

            while (j < k) {

                int sum = nums[i] + nums[j] + nums[k];
                if(Math.abs(sum - target) < Math.abs(closest - target)){
                    closest = sum;
                }

                if (sum == target) {
                    return sum;
                }else if (sum < target) {
                    j++;
                }else {
                    k--;
                }
            }
            i++;
        }

        return closest;
    }
}