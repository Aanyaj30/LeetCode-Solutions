// ==========================================================
// 2301. Match Substring After Replacement
// Difficulty : Hard
// Language   : Java
// Solution   : #1
// Runtime    : 108 ms (Beats 62%)
// Memory     : 46.6 MB (Beats 40%)
// Link       : https://leetcode.com/problems/match-substring-after-replacement/
// ==========================================================

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];

        for (char[] m : mappings) {
            canReplace[m[0]][m[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            int j = 0;

            while (j < m) {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a != b && !canReplace[a][b]) {
                    break;
                }
                j++;
            }

            if (j == m) {
                return true;
            }
        }
        return false;
    }
}
