// ==========================================================
// 345. Reverse Vowels of a String
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 3 ms (Beats 76%)
// Memory     : 45.9 MB (Beats 84%)
// Link       : https://leetcode.com/problems/reverse-vowels-of-a-string/
// ==========================================================

class Solution {
    public boolean isVowel(char c){
        char ch = Character.toLowerCase(c);
        if(ch == 'a' || ch == 'e' || ch=='i' || ch=='o' || ch=='u'){
            return true;
        }
        return false;
    }
    public String reverseVowels(String s) {
        char arr[] = s.toCharArray();
        int i=0, j=arr.length-1;
        while(i<j){
            if(!isVowel(arr[i])){
                i++;
            }
            if(!isVowel(arr[j])){
                j--;
            }
            if(isVowel(arr[i]) && isVowel(arr[j])){
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
        }
        return new String(arr);
    }
}