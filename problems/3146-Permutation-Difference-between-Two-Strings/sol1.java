// ==========================================================
// 3146. Permutation Difference between Two Strings
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 5 ms (Beats 1%)
// Memory     : 44.7 MB (Beats 6%)
// Link       : https://leetcode.com/problems/permutation-difference-between-two-strings/
// ==========================================================

class Solution {
    public int findPermutationDifference(String s, String t) {
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();
        int sum = 0;
        for(int i=0; i<s.length(); i++){
            map1.put(s.charAt(i), i);
        }
        for(int i=0; i<t.length(); i++){
            map2.put(t.charAt(i), i);
        }
        for(char ch:map1.keySet()){
            if(map2.containsKey(ch)){
                sum += Math.abs(map1.get(ch) - map2.get(ch));
            }
        }
        return sum;
    }
}