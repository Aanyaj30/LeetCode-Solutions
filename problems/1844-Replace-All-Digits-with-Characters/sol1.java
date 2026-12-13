// ==========================================================
// 1844. Replace All Digits with Characters
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 42.7 MB (Beats 22%)
// Link       : https://leetcode.com/problems/replace-all-digits-with-characters/
// ==========================================================

class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length; i += 2) {
            int x = arr[i] - '0';

            arr[i] = (char) (arr[i - 1] + x);
        }

        return new String(arr);
    }
}
