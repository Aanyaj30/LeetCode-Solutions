// ==========================================================
// 1791. Find Center of Star Graph
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 30 ms (Beats 7%)
// Memory     : 126 MB (Beats 11%)
// Link       : https://leetcode.com/problems/find-center-of-star-graph/
// ==========================================================

class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            for(int j=0; j<2; j++){
                map.put(edges[i][j], map.getOrDefault(edges[i][j], 0) + 1);
            }
        }
        for(int x:map.keySet()){
            if(map.get(x) == n){
                return x;
            }
        }
        return -1;
    }
}