// ==========================================================
// 3005. Count Elements With Maximum Frequency
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 74%)
// Memory     : 43.5 MB (Beats 60%)
// Link       : https://leetcode.com/problems/count-elements-with-maximum-frequency/
// ==========================================================

class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int x:nums){
            map.put(x, map.getOrDefault(x,0)+1);
        }
        int max=0;
        for(int x:nums){
            max = Math.max(max, map.get(x));
        }
        int freq=0;
        for(int x: map.keySet()){
            if(map.get(x) == max){
                freq+=max;
            }
        }
        return freq;
    }
}