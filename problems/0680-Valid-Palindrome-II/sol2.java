// ==========================================================
// 680. Valid Palindrome II
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 4 ms (Beats 100%)
// Memory     : 47 MB (Beats 93%)
// Link       : https://leetcode.com/problems/valid-palindrome-ii/
// ==========================================================

class Solution {
    public boolean validPalindrome(String s) {
        int left = 0, right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return check(s, left + 1, right) ||
                       check(s, left, right - 1);
            }
            left++;
            right--;
        }
        return true;
    }

    private boolean check(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l++) != s.charAt(r--)) {
                return false;
            }
        }
        return true;
    }
}
