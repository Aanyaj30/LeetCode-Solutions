// ==========================================================
// 258. Add Digits
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 49%)
// Memory     : 42 MB (Beats 85%)
// Link       : https://leetcode.com/problems/add-digits/
// ==========================================================

class Solution {
    public int addDigits(int num) {
        int sum=0;
        while(num!=0){
            int d = num%10;
            sum += d;
            num = num/10;
            if(num == 0 && sum > 9){
                num = sum;
                sum = 0;
            }
        }
        return sum;
    }
}