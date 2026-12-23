// ==========================================================
// 2262. Total Appeal of A String
// Difficulty : Hard
// Language   : Java
// Solution   : #1
// Runtime    : 6 ms (Beats 97%)
// Memory     : 46.5 MB (Beats 44%)
// Link       : https://leetcode.com/problems/total-appeal-of-a-string/
// ==========================================================

class Solution {
    public long appealSum(String s) {
        long ans = 0;
        long sum = 0;

        int[] last = new int[26];

        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        for (int i = 0; i < s.length(); i++) {

            int ch = s.charAt(i) - 'a';

            sum += i - last[ch];

            ans += sum;

            last[ch] = i;
        }

        return ans;
    }
}