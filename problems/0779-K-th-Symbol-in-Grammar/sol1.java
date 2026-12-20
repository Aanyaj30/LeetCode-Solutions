// ==========================================================
// 779. K-th Symbol in Grammar
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 41.8 MB (Beats 8%)
// Link       : https://leetcode.com/problems/k-th-symbol-in-grammar/
// ==========================================================

class Solution {
    public int kthGrammar(int n, int k) {
        if(k==1) return 0;

        int currCols = (int)Math.pow(2, n-1);
        int prevCols = currCols/2;
        if(k>prevCols){
            return 1 - kthGrammar(n-1, k-prevCols);
        }else{
            return kthGrammar(n-1, k);
        }
    }
}