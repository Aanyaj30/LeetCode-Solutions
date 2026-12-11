// ==========================================================
// 3983. Subsequence After One Replacement
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 22 ms (Beats 16%)
// Memory     : 47.9 MB (Beats 6%)
// Link       : https://leetcode.com/problems/subsequence-after-one-replacement/
// ==========================================================

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, -1);
        Arrays.fill(right, -1);

        // Match prefix of s in t
        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) {
                break;
            }

            left[i] = j++;
        }

        // Match suffix of s in t
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) {
                break;
            }

            right[i] = j--;
        }

        // Try replacing each index
        for (int i = 0; i < n; i++) {
            int l = (i == 0) ? -1 : left[i - 1];
            int r = (i == n - 1) ? m : right[i + 1];

            if ((i == 0 || l != -1) &&
                (i == n - 1 || r != -1) &&
                l + 1 < r) {
                return true;
            }
        }

        return false;
    }
}