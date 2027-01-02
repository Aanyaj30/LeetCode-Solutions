// ==========================================================
// 1614. Maximum Nesting Depth of the Parentheses
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 62%)
// Memory     : 42.2 MB (Beats 81%)
// Link       : https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/
// ==========================================================

class Solution {
    public int maxDepth(String s) {
        Stack<Character> stack = new Stack<>();
        int count = 0;
        int maxCount = 0;
        for(char c: s.toCharArray()){
            if(c == '('){
                stack.push(c);
                count++;
                maxCount = Math.max(count, maxCount);
            }else if(c == ')'){
                if(stack.peek() == '('){
                    stack.pop();
                    count--;
                }
            }
        }
        return maxCount;
    }
}