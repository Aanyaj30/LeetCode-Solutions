// ==========================================================
// 3894. Traffic Signal Color
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 100%)
// Memory     : 43 MB (Beats 30%)
// Link       : https://leetcode.com/problems/traffic-signal-color/
// ==========================================================

class Solution {
    public String trafficSignal(int timer) {
        if(timer == 0){
            return "Green";
        }else if(timer == 30){
            return "Orange";
        }else if(timer > 30 && timer <= 90){
            return "Red";
        }
        return "Invalid";
    }
}