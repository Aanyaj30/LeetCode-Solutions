// ==========================================================
// 3842. Toggle Light Bulbs
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 8 ms (Beats 40%)
// Memory     : 46.4 MB (Beats 32%)
// Link       : https://leetcode.com/problems/toggle-light-bulbs/
// ==========================================================

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> result = new ArrayList<>();
        for(int bulb:bulbs){
            if(!result.contains(bulb)){
                result.add(bulb);
            }else{
                result.remove(Integer.valueOf(bulb));
            }
        }
        Collections.sort(result);
        return result;
    }
}