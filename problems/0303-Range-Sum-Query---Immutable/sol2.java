// ==========================================================
// 303. Range Sum Query - Immutable
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 8 ms (Beats 84%)
// Memory     : 47.3 MB (Beats 56%)
// Link       : https://leetcode.com/problems/range-sum-query-immutable/
// ==========================================================

class NumArray {
    int[] prefix;

    public NumArray(int[] nums) {
        prefix = new int[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
    }

    public int sumRange(int left, int right) {
        return prefix[right + 1] - prefix[left];
    }
}
