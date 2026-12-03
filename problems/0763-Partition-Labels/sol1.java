// ==========================================================
// 763. Partition Labels
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 9 ms (Beats 34%)
// Memory     : 43.9 MB (Beats 11%)
// Link       : https://leetcode.com/problems/partition-labels/
// ==========================================================

class Solution {
    public List<Integer> partitionLabels(String s) {
        int partitionStart = 0;
        int partitionEnd = 0;
        List<Integer> list = new ArrayList<>();
        Map<Character, Integer> map = new HashMap<>();

        for(int i=0; i<s.length(); i++){
            map.put(s.charAt(i), i);
        }
        for(int i=0; i<s.length(); i++){
            char curr = s.charAt(i);
            int lastIndex = map.get(curr);
            partitionEnd = Math.max(partitionEnd, lastIndex);

            if(i==partitionEnd){
                list.add(partitionEnd-partitionStart+1);
                partitionStart = i+1;
            }
        }
        return list;
    }
}