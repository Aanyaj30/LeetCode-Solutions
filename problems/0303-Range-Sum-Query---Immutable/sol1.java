// ==========================================================
// 303. Range Sum Query - Immutable
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 63 ms (Beats 5%)
// Memory     : 47.4 MB (Beats 41%)
// Link       : https://leetcode.com/problems/range-sum-query-immutable/
// ==========================================================

class NumArray {
    int nums[];
    public NumArray(int[] nums) {
        this.nums = nums;
    }
    
    public int sumRange(int left, int right) {
        int sum=0;
        for(int i=left; i<=right; i++){
            sum+=nums[i];
        }
        return sum;
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */