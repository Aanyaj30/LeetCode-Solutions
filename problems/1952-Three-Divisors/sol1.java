// ==========================================================
// 1952. Three Divisors
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 81%)
// Memory     : 41.3 MB (Beats 93%)
// Link       : https://leetcode.com/problems/three-divisors/
// ==========================================================

class Solution {
    public boolean isThree(int n) {
        int count=0;
        for(int i=1; i<=n; i++){
            if(n%i == 0){
                count++;
            }
            if(count == 4){
                return false;
            }
        }
        return count==3;
    }
}