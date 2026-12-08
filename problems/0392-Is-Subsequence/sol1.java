// ==========================================================
// 392. Is Subsequence
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 75%)
// Memory     : 42.2 MB (Beats 81%)
// Link       : https://leetcode.com/problems/is-subsequence/
// ==========================================================

class Solution {
    public boolean isSubsequence(String s, String t) {
        int i = 0, j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }

        return i == s.length();
    }
}
