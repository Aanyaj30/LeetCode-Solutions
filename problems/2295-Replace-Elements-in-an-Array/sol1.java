// ==========================================================
// 2295. Replace Elements in an Array
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 42 ms (Beats 58%)
// Memory     : 142.1 MB (Beats 84%)
// Link       : https://leetcode.com/problems/replace-elements-in-an-array/
// ==========================================================

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store each number and its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Apply operations
        for (int[] op : operations) {

            int oldValue = op[0];
            int newValue = op[1];

            int index = map.get(oldValue);

            nums[index] = newValue;

            map.remove(oldValue);
            map.put(newValue, index);
        }

        return nums;
    }
}
