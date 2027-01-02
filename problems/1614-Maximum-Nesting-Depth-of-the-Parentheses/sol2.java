// ==========================================================
// 1614. Maximum Nesting Depth of the Parentheses
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 1 ms (Beats 62%)
// Memory     : 42.7 MB (Beats 6%)
// Link       : https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/
// ==========================================================

class Solution {
    public int maxDepth(String s) {
        int count = 0;
        int maxCount = 0;
        for(char c: s.toCharArray()){
            if(c == '('){
                count++;
                maxCount = Math.max(count, maxCount);
            }else if(c == ')'){
                count--;
            }
        }
        return maxCount;
    }
}