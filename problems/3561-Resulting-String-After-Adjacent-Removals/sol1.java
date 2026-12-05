// ==========================================================
// 3561. Resulting String After Adjacent Removals
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 83 ms (Beats 81%)
// Memory     : 47.6 MB (Beats 76%)
// Link       : https://leetcode.com/problems/resulting-string-after-adjacent-removals/
// ==========================================================

class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (sb.length() > 0) {
                char last = sb.charAt(sb.length() - 1);

                if (Math.abs(ch - last) == 1 || Math.abs(ch - last) == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }

            sb.append(ch);
        }

        return sb.toString();
    }
}