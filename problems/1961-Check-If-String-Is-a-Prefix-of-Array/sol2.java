// ==========================================================
// 1961. Check If String Is a Prefix of Array
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 1 ms (Beats 99%)
// Memory     : 43.9 MB (Beats 8%)
// Link       : https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
// ==========================================================

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder ans = new StringBuilder();
        for(String str:words){
            ans.append(str);
            if(ans.toString().equals(s)){
                return true;
            }
        }
        return false;
    }
}