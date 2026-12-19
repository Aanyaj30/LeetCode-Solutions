// ==========================================================
// 1961. Check If String Is a Prefix of Array
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 31%)
// Memory     : 43.7 MB (Beats 18%)
// Link       : https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
// ==========================================================

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ans = "";
        for(String str:words){
            ans += str;
            if(ans.equals(s)){
                return true;
            }
        }
        return false;
    }
}