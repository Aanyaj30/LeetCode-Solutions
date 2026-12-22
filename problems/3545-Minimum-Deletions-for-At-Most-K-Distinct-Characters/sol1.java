// ==========================================================
// 3545. Minimum Deletions for At Most K Distinct Characters
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 5 ms (Beats 44%)
// Memory     : 43.8 MB (Beats 23%)
// Link       : https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/
// ==========================================================

class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        if(map.size() <= k){
            return 0;
        }
        ArrayList<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);

        int delChar = map.size()-k;
        int count=0;
        
        for(int i=0; i<delChar; i++){
            count += list.get(i);
        }
        return count;
    }
}