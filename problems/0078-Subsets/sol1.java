// ==========================================================
// 78. Subsets
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 99%)
// Memory     : 43.7 MB (Beats 34%)
// Link       : https://leetcode.com/problems/subsets/
// ==========================================================

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        solve(0, nums, new ArrayList<>(), result);
        return result;
    }
    private void solve(int index, int[] nums, ArrayList<Integer> tempRes, List<List<Integer>> result) {
        if(index == nums.length){
            result.add(tempRes);
            return;
        }
        //include
        ArrayList<Integer> temp = new ArrayList<>(tempRes);
        temp.add(nums[index]);
        solve(index+1, nums, temp, result);

        //skip
        solve(index+1, nums, new ArrayList<>(tempRes), result);
    }

}