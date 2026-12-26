// ==========================================================
// 229. Majority Element II
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 14 ms (Beats 41%)
// Memory     : 52.3 MB (Beats 22%)
// Link       : https://leetcode.com/problems/majority-element-ii/
// ==========================================================

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num:nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        List<Integer> result = new ArrayList<>();
        int freq = nums.length/3;
        for(int key:map.keySet()){
            if(map.get(key) > freq){
                result.add(key);
            }
        }
        return result;
    }
}