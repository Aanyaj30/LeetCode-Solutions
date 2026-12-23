// ==========================================================
// 2614. Prime In Diagonal
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 5 ms (Beats 82%)
// Memory     : 81.8 MB (Beats 84%)
// Link       : https://leetcode.com/problems/prime-in-diagonal/
// ==========================================================

class Solution {
    private boolean isPrime(int num){
        if(num <= 1) {
            return false;
        }
        for(int i = 2; i * i <= num; i++) {

            if(num % i == 0) {
                return false;
            }
        }
        return true;
    }
    public int diagonalPrime(int[][] nums) {
        int prime = 0;
        int n = nums.length;
        for(int i=0; i<n; i++){
            if(isPrime(nums[i][i])){
                prime = Math.max(prime, nums[i][i]);
            }
            if(isPrime(nums[i][n-1-i])){
                prime = Math.max(prime, nums[i][n-1-i]);
            }
        }
        return prime;
    }
}