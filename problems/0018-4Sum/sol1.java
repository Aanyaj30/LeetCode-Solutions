// ==========================================================
// 18. 4Sum
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 11 ms (Beats 92%)
// Memory     : 45.4 MB (Beats 45%)
// Link       : https://leetcode.com/problems/4sum/
// ==========================================================

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        Arrays.sort(nums);

        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        int a = 0;

        while (a < n - 3) {

            long minSum = (long) nums[a] + nums[a+1] + nums[a+2] + nums[a+3];

            if (minSum > target) {
                break;
            }

            long maxSum = (long) nums[a] + nums[n-3] + nums[n-2] + nums[n-1];

            if (maxSum < target) {
                a++;
                continue;
            }

            int b = a + 1;
            while(b < n-2){
                int c = b + 1;
                int d = n - 1;

            while (c < d) {

                long sum = (long)nums[a] + nums[b] + nums[c] + nums[d];

                if (sum == target) {
                    ans.add(new ArrayList<>(
                        List.of(nums[a], nums[b], nums[c], nums[d])
                    ));
                    c++;
                    d--;

                    while (c < d && nums[c] == nums[c - 1]) {
                        c++;
                    }
                    while (c < d && nums[d] == nums[d + 1]) {
                        d--;
                    }

                } else if (sum < target) {
                    c++;
                    while (c < d && nums[c] == nums[c - 1]) {
                        c++;
                    }

                } else {
                    d--;
                    while (c < d && nums[d] == nums[d + 1]) {
                        d--;
                    }
                }
            }
            b++;
            while (b < n - 2 && nums[b] == nums[b - 1]) {
                b++;
            }
        }
        a++;
        while (a < n - 3 && nums[a] == nums[a - 1]) {
            a++;
        }

    }
    return ans;
    }
}