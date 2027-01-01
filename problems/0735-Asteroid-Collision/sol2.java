// ==========================================================
// 735. Asteroid Collision
// Difficulty : Medium
// Language   : Java
// Solution   : #2
// Runtime    : 1 ms (Beats 100%)
// Memory     : 46.1 MB (Beats 91%)
// Link       : https://leetcode.com/problems/asteroid-collision/
// ==========================================================

class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        int[] stack = new int[asteroids.length];
        int top = -1;

        for (int x : asteroids) {

            boolean alive = true;

            while (alive && x < 0 && top >= 0 && stack[top] > 0) {

                if (stack[top] < -x) {
                    top--;
                }
                else if (stack[top] == -x) {
                    top--;
                    alive = false;
                }
                else {
                    alive = false;
                }
            }

            if (alive) {
                stack[++top] = x;
            }
        }

        return Arrays.copyOf(stack, top + 1);
    }
}
