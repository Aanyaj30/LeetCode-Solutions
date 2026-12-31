// ==========================================================
// 150. Evaluate Reverse Polish Notation
// Difficulty : Medium
// Language   : Java
// Solution   : #2
// Runtime    : 4 ms (Beats 98%)
// Memory     : 45.1 MB (Beats 12%)
// Link       : https://leetcode.com/problems/evaluate-reverse-polish-notation/
// ==========================================================

class Solution {
    public int evalRPN(String[] tokens) {

        int[] stack = new int[tokens.length];
        int top = -1;

        for (String token : tokens) {

            if (token.equals("+") || token.equals("-") ||
                token.equals("*") || token.equals("/")) {

                int b = stack[top--];
                int a = stack[top--];

                switch(token) {
                    case "+":
                        stack[++top] = a + b;
                        break;

                    case "-":
                        stack[++top] = a - b;
                        break;

                    case "*":
                        stack[++top] = a * b;
                        break;

                    case "/":
                        stack[++top] = a / b;
                        break;
                }

            } else {
                stack[++top] = Integer.parseInt(token);
            }
        }

        return stack[top];
    }
}