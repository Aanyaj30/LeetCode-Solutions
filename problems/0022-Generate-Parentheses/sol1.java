// ==========================================================
// 22. Generate Parentheses
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 3 ms (Beats 24%)
// Memory     : 44.5 MB (Beats 12%)
// Link       : https://leetcode.com/problems/generate-parentheses/
// ==========================================================

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        solve(n, n, ans, "");
        return ans;
    }
    private void solve(int open, int closed, List<String> ans, String s){
        
        if(open == 0 && closed == 0){
            ans.add(s);
            return;
        }
        if(open == closed){
            solve(open-1, closed, ans, s + "(");
        }else if(open == 0){
            solve(open, closed-1, ans, s + ")");
        }else{
            //open
            solve(open-1, closed, ans, s + "(");
            //closed
            solve(open, closed-1, ans, s + ")");
        }
    }
}