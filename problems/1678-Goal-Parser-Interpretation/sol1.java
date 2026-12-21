// ==========================================================
// 1678. Goal Parser Interpretation
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 42.3 MB (Beats 60%)
// Link       : https://leetcode.com/problems/goal-parser-interpretation/
// ==========================================================

class Solution {
    public String interpret(String command) {
        StringBuilder sb = new StringBuilder();
        int i=0;
        while(i<command.length()){
            if(command.charAt(i) == 'G'){
                sb.append("G");
                i++;
            }else if(command.charAt(i) == '(' && command.charAt(i+1) == ')'){
                sb.append("o");
                i+=2;
            }else{
                sb.append("al");
                i+=4;
            }
        }
        return sb.toString();
    }
}