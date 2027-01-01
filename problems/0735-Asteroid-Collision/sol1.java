// ==========================================================
// 735. Asteroid Collision
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 7 ms (Beats 12%)
// Memory     : 46.5 MB (Beats 49%)
// Link       : https://leetcode.com/problems/asteroid-collision/
// ==========================================================

class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        Stack<Integer> s = new Stack<>();

        for (int x : asteroids) {
            boolean alive = true;

            while (alive && x < 0 && !s.isEmpty() && s.peek() > 0) {

                if (s.peek() < Math.abs(x)) {
                    s.pop();
                }
                else if (s.peek() == Math.abs(x)) {
                    s.pop();
                    alive = false;
                }
                else {
                    alive = false;
                }
            }

            if (alive) {
                s.push(x);
            }
        }

        int[] result = new int[s.size()];

        for (int i = result.length - 1; i >= 0; i--) {
            result[i] = s.pop();
        }

        return result;
    }
}
