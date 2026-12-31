// ==========================================================
// 150. Evaluate Reverse Polish Notation
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 8 ms (Beats 15%)
// Memory     : 45 MB (Beats 17%)
// Link       : https://leetcode.com/problems/evaluate-reverse-polish-notation/
// ==========================================================

class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> s = new Stack<>();
        for(String token:tokens){

            if(token.equals("+") || token.equals("-") ||
            token.equals("*") || token.equals("/")) {
                
                int b = s.pop();
                int a = s.pop();
                int result = 0;

                switch(token) {
                    case "+":
                        result = a + b;
                        break;

                    case "-":
                        result = a - b;
                        break;

                    case "*":
                        result = a * b;
                        break;

                    case "/":
                        result = a / b;
                        break;
                }

                s.push(result);

            } else {
                s.push(Integer.parseInt(token));
            }
        }
        return s.pop();
    }
}