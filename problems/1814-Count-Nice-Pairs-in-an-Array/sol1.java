// ==========================================================
// 1814. Count Nice Pairs in an Array
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 40 ms (Beats 44%)
// Memory     : 75.5 MB (Beats 17%)
// Link       : https://leetcode.com/problems/count-nice-pairs-in-an-array/
// ==========================================================

class Solution {
    public int rev(int num) {
        int rev = 0;
        while (num != 0) {
            int d = num % 10;
            rev = rev * 10 + d;
            num /= 10;
        }
        return rev;
    }

    public int countNicePairs(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        long count = 0;
        int mod = 1_000_000_007;

        for (int num : nums) {
            int key = num - rev(num);

            count = (count + map.getOrDefault(key, 0)) % mod;

            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        return (int) count;
    }
}