// ==========================================================
// 2060. Check if an Original String Exists Given Two Encoded Strings
// Difficulty : Hard
// Language   : Java
// Solution   : #1
// Runtime    : 335 ms (Beats 18%)
// Memory     : 68 MB (Beats 82%)
// Link       : https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/
// ==========================================================

import java.util.*;

class Solution {
    Set<String> visited = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        return dfs(s1, s2, 0, 0, 0);
    }

    public boolean dfs(String s1, String s2, int i, int j, int diff) {

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        visited.add(key);

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        // Read a number from s1
        int num = 0;
        for (int x = i; x < s1.length() && Character.isDigit(s1.charAt(x)); x++) {
            num = num * 10 + s1.charAt(x) - '0';

            if (dfs(s1, s2, x + 1, j, diff + num)) {
                return true;
            }
        }

        // Read a number from s2
        num = 0;
        for (int x = j; x < s2.length() && Character.isDigit(s2.charAt(x)); x++) {
            num = num * 10 + s2.charAt(x) - '0';

            if (dfs(s1, s2, i, x + 1, diff - num)) {
                return true;
            }
        }

        // If s1 has extra characters, consume one letter from s1
        if (diff < 0 && i < s1.length() && Character.isLetter(s1.charAt(i))) {
            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                return true;
            }
        }

        // If s2 has extra characters, consume one letter from s2
        if (diff > 0 && j < s2.length() && Character.isLetter(s2.charAt(j))) {
            if (dfs(s1, s2, i, j + 1, diff - 1)) {
                return true;
            }
        }

        // Match equal letters when balanced
        if (diff == 0 && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && s1.charAt(i) == s2.charAt(j)) {

            if (dfs(s1, s2, i + 1, j + 1, 0)) {
                return true;
            }
        }

        return false;
    }
}