// ==========================================================
// 151. Reverse Words in a String
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 8 ms (Beats 40%)
// Memory     : 43.5 MB (Beats 93%)
// Link       : https://leetcode.com/problems/reverse-words-in-a-string/
// ==========================================================

class Solution {
    public String reverseWords(String s) {
        String arr[] = s.trim().split("\\s+");
        int i = 0, j = arr.length - 1;
        while (i < j) {
            String temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }
        return String.join(" ", arr);
    }
}