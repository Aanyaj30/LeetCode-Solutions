// ==========================================================
// 1796. Second Largest Digit in a String
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 83%)
// Memory     : 43 MB (Beats 33%)
// Link       : https://leetcode.com/problems/second-largest-digit-in-a-string/
// ==========================================================

class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;

        for(char c: s.toCharArray()){
            if(c == '0' || c == '1' || c == '2' || c == '3' || c == '4' || c == '5' || c == '6' || c == '7' || c == '8' || c == '9'){

                int num = c - '0';
                if(num > largest){
                    secondLargest = largest;
                    largest = num;
                }else if(num > secondLargest && num < largest){
                    secondLargest = num;
                }
            }
        }
        return secondLargest;
    }
}