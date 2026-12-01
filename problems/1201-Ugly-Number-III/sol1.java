// ==========================================================
// 1201. Ugly Number III
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 41.7 MB (Beats 40%)
// Link       : https://leetcode.com/problems/ugly-number-iii/
// ==========================================================

class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1, high = 2000000000L;

        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        while (low < high) {
            long mid = low + (high - low) / 2;

            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / ac - mid / bc
                       + mid / abc;

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    public long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }

    public long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }
}