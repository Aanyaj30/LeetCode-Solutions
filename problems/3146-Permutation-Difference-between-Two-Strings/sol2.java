// ==========================================================
// 3146. Permutation Difference between Two Strings
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 1 ms (Beats 100%)
// Memory     : 43.4 MB (Beats 61%)
// Link       : https://leetcode.com/problems/permutation-difference-between-two-strings/
// ==========================================================

class Solution {
    public int findPermutationDifference(String s, String t) {
        int[] arr = new int[26];
        int sum = 0;

        for(int i = 0; i < s.length(); i++) {
            arr[s.charAt(i) - 'a'] = i;
        }

        for(int i = 0; i < t.length(); i++) {
            sum += Math.abs(arr[t.charAt(i) - 'a'] - i);
        }

        return sum;
    }
}