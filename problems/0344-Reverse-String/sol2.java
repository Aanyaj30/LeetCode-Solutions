// ==========================================================
// 344. Reverse String
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 1 ms (Beats 80%)
// Memory     : 47.8 MB (Beats 52%)
// Link       : https://leetcode.com/problems/reverse-string/
// ==========================================================

class Solution {
    public void reverseString(char[] s) {
        for(int i=0; i<s.length/2; i++){
            char temp = s[i];
            s[i] = s[s.length-i-1];
            s[s.length-i-1] = temp;
        }
    }
}