// ==========================================================
// 3964. Minimum Lights to Illuminate a Road
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 9 ms (Beats 84%)
// Memory     : 193.2 MB (Beats 70%)
// Link       : https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/
// ==========================================================

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for(int i = 0; i < n; i++) {
            if(lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int active = 0;
        int bulbs = 0;

        for(int i = 0; i < n; i++) {
            active += diff[i];

            if(active == 0) {
                bulbs++;

                // Place additional bulb at i + 1.
                // Its coverage starts at i.
                int right = Math.min(n - 1, i + 2);

                diff[i]++;
                if(right + 1 <= n) {
                    diff[right + 1]--;
                }

                active++;
            }
        }

        return bulbs;
    }
}