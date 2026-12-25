// ==========================================================
// 672. Bulb Switcher II
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 35%)
// Memory     : 41.4 MB (Beats 88%)
// Link       : https://leetcode.com/problems/bulb-switcher-ii/
// ==========================================================

class Solution {
    public int flipLights(int n, int presses) {
        Set<Integer> set = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            int state = 0;

            for (int i = 0; i < Math.min(n, 6); i++) {
                int bulb = i + 1;
                boolean on = true;

                // Button 1: All bulbs
                if ((mask & 1) != 0) on = !on;

                // Button 2: Even bulbs
                if ((mask & 2) != 0 && bulb % 2 == 0)
                    on = !on;

                // Button 3: Odd bulbs
                if ((mask & 4) != 0 && bulb % 2 == 1)
                    on = !on;

                // Button 4: 1, 4, 7, 10...
                if ((mask & 8) != 0 && (bulb - 1) % 3 == 0)
                    on = !on;

                if (on) {
                    state |= (1 << i);
                }
            }

            set.add(state);
        }

        return set.size();
    }
}
