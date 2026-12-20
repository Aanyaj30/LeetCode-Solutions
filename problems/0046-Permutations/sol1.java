// ==========================================================
// 46. Permutations
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 45 MB (Beats 59%)
// Link       : https://leetcode.com/problems/permutations/
// ==========================================================

class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        solve(0, nums, result);
        return result;
    }
    private void solve(int index, int[] nums, List<List<Integer>> result){
        if(index == nums.length){
            List<Integer> tempRes = new ArrayList<>();
            for(int num:nums){
                tempRes.add(num);
            }
            result.add(tempRes);
            return;
        }
        for(int i=index; i<nums.length; i++){
            swap(nums, i, index);
            solve(index+1, nums, result);
            swap(nums, i, index);
        }
    }
    private void swap(int nums[], int x, int y){
        int temp = nums[x];
        nums[x] = nums[y];
        nums[y] = temp;
    }
}