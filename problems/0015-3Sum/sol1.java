// ==========================================================
// 15. 3Sum
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 46 ms (Beats 17%)
// Memory     : 58.5 MB (Beats 70%)
// Link       : https://leetcode.com/problems/3sum/
// ==========================================================

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        int i = 0;

        while (i < n - 2) {

            int j = i + 1;
            int k = n - 1;

            while (j < k) {

                int sum = nums[i] + nums[j] + nums[k];

                if (sum == 0) {
                    ans.add(new ArrayList<>(
                        List.of(nums[i], nums[j], nums[k])
                    ));
                    j++;
                    k--;

                    while (j < k && nums[j] == nums[j - 1]) {
                        j++;
                    }
                    while (j < k && nums[k] == nums[k + 1]) {
                        k--;
                    }

                } else if (sum < 0) {
                    j++;
                    while (j < k && nums[j] == nums[j - 1]) {
                        j++;
                    }

                } else {
                    k--;
                    while (j < k && nums[k] == nums[k + 1]) {
                        k--;
                    }
                }
            }
            i++;
            while (i < n - 2 && nums[i] == nums[i - 1]) {
                i++;
            }
        }

        return ans;
    }
}