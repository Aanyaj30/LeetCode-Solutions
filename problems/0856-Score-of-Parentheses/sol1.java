// ==========================================================
// 856. Score of Parentheses
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 59%)
// Memory     : 42.2 MB (Beats 43%)
// Link       : https://leetcode.com/problems/score-of-parentheses/
// ==========================================================

class Solution {
    public int scoreOfParentheses(String s) {
        Stack<Integer> stack = new Stack<>();

        for(char c : s.toCharArray()) {

            if(c == '(') {
                stack.push(0);
            }
            else {
                int count = 0;

                while(stack.peek() != 0) {
                    count += stack.pop();
                }

                stack.pop(); // Remove the 0

                if(count == 0) {
                    stack.push(1);
                }
                else {
                    stack.push(2 * count);
                }
            }
        }

        int ans = 0;

        while(!stack.isEmpty()) {
            ans += stack.pop();
        }

        return ans;
    }
}