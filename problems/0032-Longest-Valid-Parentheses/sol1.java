// ==========================================================
// 32. Longest Valid Parentheses
// Difficulty : Hard
// Language   : Java
// Solution   : #1
// Runtime    : 6 ms (Beats 69%)
// Memory     : 47.5 MB (Beats 10%)
// Link       : https://leetcode.com/problems/longest-valid-parentheses/
// ==========================================================

class Solution {
    public int longestValidParentheses(String s) {

        Stack<Integer> stack = new Stack<>();
        stack.push(-1);

        int maxCount = 0;

        for(int i = 0; i < s.length(); i++) {

            if(s.charAt(i) == '(') {
                stack.push(i);
            }
            else {
                stack.pop();

                if(stack.isEmpty()) {
                    stack.push(i);
                }
                else {
                    int count = i - stack.peek();
                    maxCount = Math.max(maxCount, count);
                }
            }
        }

        return maxCount;
    }
}