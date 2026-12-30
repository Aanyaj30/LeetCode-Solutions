// ==========================================================
// 2053. Kth Distinct String in an Array
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 7 ms (Beats 77%)
// Memory     : 45.7 MB (Beats 57%)
// Link       : https://leetcode.com/problems/kth-distinct-string-in-an-array/
// ==========================================================

class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        for(String x:arr){
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
        int count = 0;
        for(String x: arr){
            if(map.get(x) == 1){
                count++;
            }
            if(count == k){
                return x;
            }
        }
        return "";
    }
}