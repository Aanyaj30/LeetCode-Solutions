// ==========================================================
// 3005. Count Elements With Maximum Frequency
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 1 ms (Beats 100%)
// Memory     : 43.1 MB (Beats 98%)
// Link       : https://leetcode.com/problems/count-elements-with-maximum-frequency/
// ==========================================================

class Solution {
    public int maxFrequencyElements(int[] nums) {
        int[] freq = new int[101];
        int max = 0;
        int total = 0;

        for (int x : nums) {
            freq[x]++;

            if (freq[x] > max) {
                max = freq[x];
                total = max;
            } 
            else if (freq[x] == max) {
                total += max;
            }
        }

        return total;
    }
}
